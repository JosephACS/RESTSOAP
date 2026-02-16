package com.uteq.profesores.service;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.database.*;
import com.uteq.profesores.model.Profesor;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Servicio para integración con Firebase Realtime Database.
 * Permite sincronizar datos de profesores en la nube.
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@Service
@Slf4j
public class FirebaseService {

    @Value("${firebase.credentials.path:}")
    private String credentialsPath;

    @Value("${firebase.database.url:}")
    private String databaseUrl;

    private DatabaseReference database;
    private boolean firebaseEnabled = false;

    /**
     * Inicializa Firebase al arrancar la aplicación
     */
    @PostConstruct
    public void initialize() {
        try {
            // Verificar que existan las credenciales
            if (credentialsPath == null || credentialsPath.isEmpty()) {
                log.warn("Firebase credentials path not configured. Firebase features disabled.");
                return;
            }

            // Inicializar Firebase Admin SDK
            FileInputStream serviceAccount = new FileInputStream(credentialsPath);

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setDatabaseUrl(databaseUrl)
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                log.info("✅ Firebase inicializado correctamente");
                log.info("📡 Database URL: {}", databaseUrl);
            }

            // Obtener referencia a la base de datos
            database = FirebaseDatabase.getInstance().getReference();
            firebaseEnabled = true;

            log.info("✅ Firebase Realtime Database conectado");

        } catch (IOException e) {
            log.error("❌ Error al inicializar Firebase: {}", e.getMessage());
            log.warn("⚠️  Firebase features disabled. Application will continue without cloud sync.");
            firebaseEnabled = false;
        }
    }

    /**
     * Guarda un profesor en Firebase Realtime Database
     * 
     * @param profesor Profesor a guardar
     * @return Firebase ID generado
     */
    public String guardarProfesor(Profesor profesor) {
        if (!firebaseEnabled) {
            log.warn("Firebase not enabled. Skipping cloud sync.");
            return null;
        }

        try {
            // Crear referencia única para el profesor
            DatabaseReference profesoresRef = database.child("profesores");
            DatabaseReference nuevoProfesorRef = profesoresRef.push();

            // Convertir profesor a Map para Firebase
            Map<String, Object> profesorData = convertirProfesorAMap(profesor);

            // Guardar de forma asíncrona
            CompletableFuture<Void> future = new CompletableFuture<>();
            
            nuevoProfesorRef.setValue(profesorData, (error, ref) -> {
                if (error != null) {
                    log.error("Error al guardar en Firebase: {}", error.getMessage());
                    future.completeExceptionally(new RuntimeException(error.getMessage()));
                } else {
                    log.info("✅ Profesor guardado en Firebase con ID: {}", ref.getKey());
                    future.complete(null);
                }
            });

            // Esperar resultado (con timeout de 5 segundos)
            future.get(5, java.util.concurrent.TimeUnit.SECONDS);

            return nuevoProfesorRef.getKey();

        } catch (Exception e) {
            log.error("Error al guardar profesor en Firebase: {}", e.getMessage());
            throw new RuntimeException("Error al sincronizar con Firebase: " + e.getMessage());
        }
    }

    /**
     * Actualiza un profesor en Firebase
     */
    public void actualizarProfesor(Profesor profesor) {
        if (!firebaseEnabled || profesor.getFirebaseId() == null) {
            return;
        }

        try {
            DatabaseReference profesorRef = database.child("profesores").child(profesor.getFirebaseId());
            Map<String, Object> updates = convertirProfesorAMap(profesor);
            
            profesorRef.updateChildren(updates, (error, ref) -> {
                if (error != null) {
                    log.error("Error al actualizar en Firebase: {}", error.getMessage());
                } else {
                    log.info("✅ Profesor actualizado en Firebase");
                }
            });

        } catch (Exception e) {
            log.error("Error al actualizar profesor en Firebase: {}", e.getMessage());
        }
    }

    /**
     * Elimina un profesor de Firebase
     */
    public void eliminarProfesor(String firebaseId) {
        if (!firebaseEnabled || firebaseId == null) {
            return;
        }

        try {
            DatabaseReference profesorRef = database.child("profesores").child(firebaseId);
            
            profesorRef.removeValue((error, ref) -> {
                if (error != null) {
                    log.error("Error al eliminar de Firebase: {}", error.getMessage());
                } else {
                    log.info("✅ Profesor eliminado de Firebase");
                }
            });

        } catch (Exception e) {
            log.error("Error al eliminar profesor de Firebase: {}", e.getMessage());
        }
    }

    /**
     * Obtiene un profesor de Firebase por su ID
     */
    public Map<String, Object> obtenerProfesor(String firebaseId) {
        if (!firebaseEnabled) {
            return null;
        }

        try {
            DatabaseReference profesorRef = database.child("profesores").child(firebaseId);
            CompletableFuture<Map<String, Object>> future = new CompletableFuture<>();

            profesorRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> data = (Map<String, Object>) dataSnapshot.getValue();
                    future.complete(data);
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    log.error("Error al leer de Firebase: {}", error.getMessage());
                    future.completeExceptionally(new RuntimeException(error.getMessage()));
                }
            });

            return future.get(5, java.util.concurrent.TimeUnit.SECONDS);

        } catch (Exception e) {
            log.error("Error al obtener profesor de Firebase: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Verifica si Firebase está habilitado y funcionando
     */
    public boolean isFirebaseEnabled() {
        return firebaseEnabled;
    }

    /**
     * Convierte un objeto Profesor a Map para Firebase
     */
    private Map<String, Object> convertirProfesorAMap(Profesor profesor) {
        Map<String, Object> map = new HashMap<>();
        
        // Información personal
        map.put("id", profesor.getId());
        map.put("cedula", profesor.getCedula());
        map.put("nombres", profesor.getNombres());
        map.put("apellidos", profesor.getApellidos());
        map.put("nombreCompleto", profesor.getNombreCompleto());
        map.put("fechaNacimiento", profesor.getFechaNacimiento().toString());
        map.put("email", profesor.getEmail());
        map.put("telefono", profesor.getTelefono());
        map.put("direccion", profesor.getDireccion());
        
        // Información académica
        map.put("tituloGrado", profesor.getTituloGrado());
        map.put("tituloMaestria", profesor.getTituloMaestria());
        map.put("tituloDoctorado", profesor.getTituloDoctorado());
        map.put("universidadGrado", profesor.getUniversidadGrado());
        map.put("anioGraduacion", profesor.getAnioGraduacion());
        map.put("numeroRegistroProfesional", profesor.getNumeroRegistroProfesional());
        
        // Información laboral
        map.put("categoriaAcademica", profesor.getCategoriaAcademica());
        map.put("anosExperiencia", profesor.getAnosExperiencia());
        map.put("horasSemanales", profesor.getHorasSemanales());
        map.put("areaEspecializacion", profesor.getAreaEspecializacion());
        map.put("salarioPropuesto", profesor.getSalarioPropuesto());
        
        // Estado
        map.put("activo", profesor.getActivo());
        map.put("estadoContratacion", profesor.getEstadoContratacion().toString());
        map.put("fechaPostulacion", profesor.getFechaPostulacion().toString());
        
        if (profesor.getFechaContratacion() != null) {
            map.put("fechaContratacion", profesor.getFechaContratacion().toString());
        }
        
        map.put("observaciones", profesor.getObservaciones());
        map.put("timestamp", System.currentTimeMillis());
        
        return map;
    }
}
