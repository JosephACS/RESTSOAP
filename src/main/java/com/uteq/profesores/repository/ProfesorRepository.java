package com.uteq.profesores.repository;

import com.uteq.profesores.model.Profesor;
import com.uteq.profesores.model.Profesor.EstadoContratacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para la entidad Profesor.
 * Proporciona métodos CRUD y consultas personalizadas.
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Long> {

    /**
     * Busca un profesor por su cédula
     */
    Optional<Profesor> findByCedula(String cedula);

    /**
     * Busca un profesor por su email
     */
    Optional<Profesor> findByEmail(String email);

    /**
     * Busca profesores por estado de contratación
     */
    List<Profesor> findByEstadoContratacion(EstadoContratacion estado);

    /**
     * Busca profesores activos
     */
    List<Profesor> findByActivoTrue();

    /**
     * Busca profesores por categoría académica
     */
    List<Profesor> findByCategoriaAcademica(String categoria);

    /**
     * Busca profesores por área de especialización
     */
    List<Profesor> findByAreaEspecializacion(String area);

    /**
     * Busca profesores con al menos X años de experiencia
     */
    List<Profesor> findByAnosExperienciaGreaterThanEqual(Integer anos);

    /**
     * Busca profesores que tengan doctorado
     */
    @Query("SELECT p FROM Profesor p WHERE p.tituloDoctorado IS NOT NULL")
    List<Profesor> findProfesoresConDoctorado();

    /**
     * Busca profesores que tengan maestría
     */
    @Query("SELECT p FROM Profesor p WHERE p.tituloMaestria IS NOT NULL")
    List<Profesor> findProfesoresConMaestria();

    /**
     * Busca profesores por Firebase ID
     */
    Optional<Profesor> findByFirebaseId(String firebaseId);

    /**
     * Cuenta profesores por estado
     */
    long countByEstadoContratacion(EstadoContratacion estado);

    /**
     * Busca profesores por nombre o apellido (búsqueda flexible)
     */
    @Query("SELECT p FROM Profesor p WHERE " +
           "LOWER(p.nombres) LIKE LOWER(CONCAT('%', :termino, '%')) OR " +
           "LOWER(p.apellidos) LIKE LOWER(CONCAT('%', :termino, '%'))")
    List<Profesor> buscarPorNombreOApellido(@Param("termino") String termino);

    /**
     * Busca profesores con salario en un rango
     */
    @Query("SELECT p FROM Profesor p WHERE p.salarioPropuesto BETWEEN :min AND :max")
    List<Profesor> findBySalarioRange(@Param("min") Double min, @Param("max") Double max);

    /**
     * Verifica si existe un profesor con esa cédula
     */
    boolean existsByCedula(String cedula);

    /**
     * Verifica si existe un profesor con ese email
     */
    boolean existsByEmail(String email);

    /**
     * Verifica si existe un profesor con ese número de registro
     */
    boolean existsByNumeroRegistroProfesional(String numero);
}
