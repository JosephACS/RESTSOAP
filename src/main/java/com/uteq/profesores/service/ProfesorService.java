package com.uteq.profesores.service;

import com.uteq.profesores.model.Profesor;
import com.uteq.profesores.model.Profesor.EstadoContratacion;
import com.uteq.profesores.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Servicio que contiene la lógica de negocio para la gestión de profesores.
 * Implementa operaciones CRUD y validaciones.
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProfesorService {

    private final ProfesorRepository profesorRepository;
    private final FirebaseService firebaseService;

    /**
     * Obtiene todos los profesores activos
     */
    @Transactional(readOnly = true)
    public List<Profesor> obtenerTodos() {
        log.info("Obteniendo todos los profesores");
        return profesorRepository.findAll();
    }

    /**
     * Obtiene solo profesores activos
     */
    @Transactional(readOnly = true)
    public List<Profesor> obtenerActivos() {
        log.info("Obteniendo profesores activos");
        return profesorRepository.findByActivoTrue();
    }

    /**
     * Obtiene un profesor por ID
     */
    @Transactional(readOnly = true)
    public Profesor obtenerPorId(Long id) {
        log.info("Buscando profesor con ID: {}", id);
        return profesorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + id));
    }

    /**
     * Obtiene un profesor por cédula
     */
    @Transactional(readOnly = true)
    public Profesor obtenerPorCedula(String cedula) {
        log.info("Buscando profesor con cédula: {}", cedula);
        return profesorRepository.findByCedula(cedula)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con cédula: " + cedula));
    }

    /**
     * Obtiene profesores por estado de contratación
     */
    @Transactional(readOnly = true)
    public List<Profesor> obtenerPorEstado(EstadoContratacion estado) {
        log.info("Obteniendo profesores con estado: {}", estado);
        return profesorRepository.findByEstadoContratacion(estado);
    }

    /**
     * Obtiene profesores por categoría académica
     */
    @Transactional(readOnly = true)
    public List<Profesor> obtenerPorCategoria(String categoria) {
        log.info("Obteniendo profesores de categoría: {}", categoria);
        return profesorRepository.findByCategoriaAcademica(categoria);
    }

    /**
     * Busca profesores por nombre o apellido
     */
    @Transactional(readOnly = true)
    public List<Profesor> buscarPorNombre(String termino) {
        log.info("Buscando profesores con término: {}", termino);
        return profesorRepository.buscarPorNombreOApellido(termino);
    }

    /**
     * Crea un nuevo profesor con validaciones
     */
    @Transactional
    public Profesor crear(Profesor profesor) {
        log.info("Creando nuevo profesor: {}", profesor.getNombreCompleto());
        
        // Validar que no exista la cédula
        if (profesorRepository.existsByCedula(profesor.getCedula())) {
            throw new RuntimeException("Ya existe un profesor con la cédula: " + profesor.getCedula());
        }
        
        // Validar que no exista el email
        if (profesorRepository.existsByEmail(profesor.getEmail())) {
            throw new RuntimeException("Ya existe un profesor con el email: " + profesor.getEmail());
        }
        
        // Validar que no exista el número de registro
        if (profesorRepository.existsByNumeroRegistroProfesional(profesor.getNumeroRegistroProfesional())) {
            throw new RuntimeException("Ya existe un profesor con el número de registro: " + 
                    profesor.getNumeroRegistroProfesional());
        }
        
        // Establecer valores por defecto
        profesor.setActivo(true);
        profesor.setEstadoContratacion(EstadoContratacion.POSTULANTE);
        profesor.setFechaPostulacion(LocalDate.now());
        
        // Guardar en PostgreSQL
        Profesor profesorGuardado = profesorRepository.save(profesor);
        log.info("Profesor creado con ID: {}", profesorGuardado.getId());
        
        // Sincronizar con Firebase
        try {
            String firebaseId = firebaseService.guardarProfesor(profesorGuardado);
            profesorGuardado.setFirebaseId(firebaseId);
            profesorGuardado = profesorRepository.save(profesorGuardado);
            log.info("Profesor sincronizado con Firebase ID: {}", firebaseId);
        } catch (Exception e) {
            log.error("Error al sincronizar con Firebase: {}", e.getMessage());
            // Continuamos aunque falle Firebase
        }
        
        return profesorGuardado;
    }

    /**
     * Actualiza un profesor existente
     */
    @Transactional
    public Profesor actualizar(Long id, Profesor profesorActualizado) {
        log.info("Actualizando profesor con ID: {}", id);
        
        Profesor profesorExistente = obtenerPorId(id);
        
        // Validar cambio de cédula
        if (!profesorExistente.getCedula().equals(profesorActualizado.getCedula())) {
            if (profesorRepository.existsByCedula(profesorActualizado.getCedula())) {
                throw new RuntimeException("Ya existe un profesor con la cédula: " + 
                        profesorActualizado.getCedula());
            }
        }
        
        // Validar cambio de email
        if (!profesorExistente.getEmail().equals(profesorActualizado.getEmail())) {
            if (profesorRepository.existsByEmail(profesorActualizado.getEmail())) {
                throw new RuntimeException("Ya existe un profesor con el email: " + 
                        profesorActualizado.getEmail());
            }
        }
        
        // Actualizar campos
        profesorExistente.setCedula(profesorActualizado.getCedula());
        profesorExistente.setNombres(profesorActualizado.getNombres());
        profesorExistente.setApellidos(profesorActualizado.getApellidos());
        profesorExistente.setFechaNacimiento(profesorActualizado.getFechaNacimiento());
        profesorExistente.setEmail(profesorActualizado.getEmail());
        profesorExistente.setTelefono(profesorActualizado.getTelefono());
        profesorExistente.setDireccion(profesorActualizado.getDireccion());
        
        profesorExistente.setTituloGrado(profesorActualizado.getTituloGrado());
        profesorExistente.setTituloMaestria(profesorActualizado.getTituloMaestria());
        profesorExistente.setTituloDoctorado(profesorActualizado.getTituloDoctorado());
        profesorExistente.setUniversidadGrado(profesorActualizado.getUniversidadGrado());
        profesorExistente.setUniversidadMaestria(profesorActualizado.getUniversidadMaestria());
        profesorExistente.setUniversidadDoctorado(profesorActualizado.getUniversidadDoctorado());
        profesorExistente.setAnioGraduacion(profesorActualizado.getAnioGraduacion());
        profesorExistente.setNumeroRegistroProfesional(profesorActualizado.getNumeroRegistroProfesional());
        
        profesorExistente.setCategoriaAcademica(profesorActualizado.getCategoriaAcademica());
        profesorExistente.setAnosExperiencia(profesorActualizado.getAnosExperiencia());
        profesorExistente.setHorasSemanales(profesorActualizado.getHorasSemanales());
        profesorExistente.setAreaEspecializacion(profesorActualizado.getAreaEspecializacion());
        profesorExistente.setMateriasImpartir(profesorActualizado.getMateriasImpartir());
        profesorExistente.setSalarioPropuesto(profesorActualizado.getSalarioPropuesto());
        profesorExistente.setObservaciones(profesorActualizado.getObservaciones());
        
        Profesor profesorGuardado = profesorRepository.save(profesorExistente);
        
        // Sincronizar con Firebase
        try {
            if (profesorGuardado.getFirebaseId() != null) {
                firebaseService.actualizarProfesor(profesorGuardado);
                log.info("Profesor actualizado en Firebase");
            }
        } catch (Exception e) {
            log.error("Error al actualizar en Firebase: {}", e.getMessage());
        }
        
        return profesorGuardado;
    }

    /**
     * Cambia el estado de contratación de un profesor
     */
    @Transactional
    public Profesor cambiarEstado(Long id, EstadoContratacion nuevoEstado) {
        log.info("Cambiando estado del profesor {} a {}", id, nuevoEstado);
        
        Profesor profesor = obtenerPorId(id);
        profesor.setEstadoContratacion(nuevoEstado);
        
        // Si se contrata, establecer fecha de contratación
        if (nuevoEstado == EstadoContratacion.CONTRATADO) {
            profesor.setFechaContratacion(LocalDate.now());
        }
        
        Profesor profesorGuardado = profesorRepository.save(profesor);
        
        // Sincronizar con Firebase
        try {
            if (profesorGuardado.getFirebaseId() != null) {
                firebaseService.actualizarProfesor(profesorGuardado);
            }
        } catch (Exception e) {
            log.error("Error al actualizar en Firebase: {}", e.getMessage());
        }
        
        return profesorGuardado;
    }

    /**
     * Desactiva un profesor (soft delete)
     */
    @Transactional
    public void desactivar(Long id) {
        log.info("Desactivando profesor con ID: {}", id);
        
        Profesor profesor = obtenerPorId(id);
        profesor.setActivo(false);
        profesor.setEstadoContratacion(EstadoContratacion.INACTIVO);
        
        profesorRepository.save(profesor);
        
        // Sincronizar con Firebase
        try {
            if (profesor.getFirebaseId() != null) {
                firebaseService.eliminarProfesor(profesor.getFirebaseId());
            }
        } catch (Exception e) {
            log.error("Error al eliminar en Firebase: {}", e.getMessage());
        }
        
        log.info("Profesor desactivado exitosamente");
    }

    /**
     * Elimina permanentemente un profesor
     */
    @Transactional
    public void eliminar(Long id) {
        log.info("Eliminando profesor con ID: {}", id);
        
        Profesor profesor = obtenerPorId(id);
        
        // Eliminar de Firebase primero
        try {
            if (profesor.getFirebaseId() != null) {
                firebaseService.eliminarProfesor(profesor.getFirebaseId());
            }
        } catch (Exception e) {
            log.error("Error al eliminar en Firebase: {}", e.getMessage());
        }
        
        // Eliminar de PostgreSQL
        profesorRepository.deleteById(id);
        log.info("Profesor eliminado permanentemente");
    }

    /**
     * Obtiene estadísticas generales
     */
    @Transactional(readOnly = true)
    public EstadisticasProfesores obtenerEstadisticas() {
        long total = profesorRepository.count();
        long activos = profesorRepository.findByActivoTrue().size();
        long postulantes = profesorRepository.countByEstadoContratacion(EstadoContratacion.POSTULANTE);
        long contratados = profesorRepository.countByEstadoContratacion(EstadoContratacion.CONTRATADO);
        long conDoctorado = profesorRepository.findProfesoresConDoctorado().size();
        long conMaestria = profesorRepository.findProfesoresConMaestria().size();
        
        return new EstadisticasProfesores(total, activos, postulantes, contratados, 
                conDoctorado, conMaestria);
    }

    /**
     * Clase interna para estadísticas
     */
    public record EstadisticasProfesores(
            long total,
            long activos,
            long postulantes,
            long contratados,
            long conDoctorado,
            long conMaestria
    ) {}
}
