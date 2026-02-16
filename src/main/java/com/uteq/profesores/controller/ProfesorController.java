package com.uteq.profesores.controller;

import com.uteq.profesores.model.Profesor;
import com.uteq.profesores.model.Profesor.EstadoContratacion;
import com.uteq.profesores.service.ProfesorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la gestión de profesores.
 * Expone endpoints HTTP para operaciones CRUD.
 * 
 * API Base: /api/profesores
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@RestController
@RequestMapping("/api/profesores")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*") // Permitir CORS para pruebas
public class ProfesorController {

    private final ProfesorService profesorService;

    /**
     * GET /api/profesores
     * Obtiene todos los profesores
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> obtenerTodos() {
        log.info("GET /api/profesores - Obteniendo todos los profesores");
        
        try {
            List<Profesor> profesores = profesorService.obtenerTodos();
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesores obtenidos exitosamente");
            response.put("cantidad", profesores.size());
            response.put("datos", profesores);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Error al obtener profesores: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", "Error al obtener profesores: " + e.getMessage()));
        }
    }

    /**
     * GET /api/profesores/activos
     * Obtiene solo profesores activos
     */
    @GetMapping("/activos")
    public ResponseEntity<Map<String, Object>> obtenerActivos() {
        log.info("GET /api/profesores/activos");
        
        try {
            List<Profesor> profesores = profesorService.obtenerActivos();
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesores activos obtenidos exitosamente");
            response.put("cantidad", profesores.size());
            response.put("datos", profesores);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * GET /api/profesores/{id}
     * Obtiene un profesor por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/profesores/{} - Obteniendo profesor", id);
        
        try {
            Profesor profesor = profesorService.obtenerPorId(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesor encontrado");
            response.put("datos", profesor);
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            log.error("Profesor no encontrado: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
                    
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * GET /api/profesores/cedula/{cedula}
     * Busca un profesor por cédula
     */
    @GetMapping("/cedula/{cedula}")
    public ResponseEntity<Map<String, Object>> obtenerPorCedula(@PathVariable String cedula) {
        log.info("GET /api/profesores/cedula/{}", cedula);
        
        try {
            Profesor profesor = profesorService.obtenerPorCedula(cedula);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesor encontrado");
            response.put("datos", profesor);
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * GET /api/profesores/estado/{estado}
     * Obtiene profesores por estado de contratación
     */
    @GetMapping("/estado/{estado}")
    public ResponseEntity<Map<String, Object>> obtenerPorEstado(@PathVariable String estado) {
        log.info("GET /api/profesores/estado/{}", estado);
        
        try {
            EstadoContratacion estadoEnum = EstadoContratacion.valueOf(estado.toUpperCase());
            List<Profesor> profesores = profesorService.obtenerPorEstado(estadoEnum);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesores obtenidos por estado: " + estado);
            response.put("cantidad", profesores.size());
            response.put("datos", profesores);
            
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("success", false, "mensaje", "Estado inválido: " + estado));
        }
    }

    /**
     * GET /api/profesores/categoria/{categoria}
     * Obtiene profesores por categoría académica
     */
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<Map<String, Object>> obtenerPorCategoria(@PathVariable String categoria) {
        log.info("GET /api/profesores/categoria/{}", categoria);
        
        try {
            List<Profesor> profesores = profesorService.obtenerPorCategoria(categoria);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesores de categoría: " + categoria);
            response.put("cantidad", profesores.size());
            response.put("datos", profesores);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * GET /api/profesores/buscar?termino=
     * Busca profesores por nombre o apellido
     */
    @GetMapping("/buscar")
    public ResponseEntity<Map<String, Object>> buscarPorNombre(@RequestParam String termino) {
        log.info("GET /api/profesores/buscar?termino={}", termino);
        
        try {
            List<Profesor> profesores = profesorService.buscarPorNombre(termino);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Búsqueda completada");
            response.put("termino", termino);
            response.put("cantidad", profesores.size());
            response.put("datos", profesores);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * GET /api/profesores/estadisticas
     * Obtiene estadísticas generales
     */
    @GetMapping("/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas() {
        log.info("GET /api/profesores/estadisticas");
        
        try {
            ProfesorService.EstadisticasProfesores stats = profesorService.obtenerEstadisticas();
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Estadísticas obtenidas");
            response.put("datos", stats);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * POST /api/profesores
     * Crea un nuevo profesor
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> crear(@Valid @RequestBody Profesor profesor) {
        log.info("POST /api/profesores - Creando profesor: {}", profesor.getNombreCompleto());
        
        try {
            Profesor profesorCreado = profesorService.crear(profesor);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesor creado exitosamente");
            response.put("datos", profesorCreado);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (RuntimeException e) {
            log.error("Error de validación: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
                    
        } catch (Exception e) {
            log.error("Error al crear profesor: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", "Error al crear profesor: " + e.getMessage()));
        }
    }

    /**
     * PUT /api/profesores/{id}
     * Actualiza un profesor existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Profesor profesor) {
        
        log.info("PUT /api/profesores/{} - Actualizando profesor", id);
        
        try {
            Profesor profesorActualizado = profesorService.actualizar(id, profesor);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesor actualizado exitosamente");
            response.put("datos", profesorActualizado);
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            if (e.getMessage().contains("no encontrado")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("success", false, "mensaje", e.getMessage()));
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
                    
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * PATCH /api/profesores/{id}/estado
     * Cambia el estado de contratación de un profesor
     */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Map<String, Object>> cambiarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        
        log.info("PATCH /api/profesores/{}/estado", id);
        
        try {
            String estadoStr = body.get("estado");
            EstadoContratacion nuevoEstado = EstadoContratacion.valueOf(estadoStr.toUpperCase());
            
            Profesor profesorActualizado = profesorService.cambiarEstado(id, nuevoEstado);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Estado actualizado a: " + nuevoEstado);
            response.put("datos", profesorActualizado);
            
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("success", false, "mensaje", "Estado inválido"));
                    
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * DELETE /api/profesores/{id}/desactivar
     * Desactiva un profesor (soft delete)
     */
    @DeleteMapping("/{id}/desactivar")
    public ResponseEntity<Map<String, Object>> desactivar(@PathVariable Long id) {
        log.info("DELETE /api/profesores/{}/desactivar", id);
        
        try {
            profesorService.desactivar(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesor desactivado exitosamente");
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * DELETE /api/profesores/{id}
     * Elimina permanentemente un profesor
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/profesores/{} - Eliminación permanente", id);
        
        try {
            profesorService.eliminar(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("mensaje", "Profesor eliminado permanentemente");
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "mensaje", e.getMessage()));
        }
    }

    /**
     * Manejo global de excepciones de validación
     */
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(
            org.springframework.web.bind.MethodArgumentNotValidException ex) {
        
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errores.put(error.getField(), error.getDefaultMessage())
        );
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("mensaje", "Errores de validación");
        response.put("errores", errores);
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
