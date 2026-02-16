package com.uteq.profesores.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Entidad que representa a un profesor en el sistema de contratación.
 * Incluye información personal, académica y laboral.
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@Entity
@Table(name = "profesores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Profesor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // === INFORMACIÓN PERSONAL ===
    
    @NotBlank(message = "La cédula es obligatoria")
    @Size(min = 10, max = 10, message = "La cédula debe tener 10 dígitos")
    @Column(unique = true, nullable = false, length = 10)
    private String cedula;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombres;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 100, message = "El apellido no puede exceder 100 caracteres")
    @Column(nullable = false, length = 100)
    private String apellidos;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe ser válido")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{10}$", message = "El teléfono debe tener 10 dígitos")
    @Column(nullable = false, length = 10)
    private String telefono;

    @NotBlank(message = "La dirección es obligatoria")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String direccion;

    // === INFORMACIÓN ACADÉMICA ===
    
    @NotBlank(message = "El título de grado es obligatorio")
    @Column(nullable = false, length = 150)
    private String tituloGrado;

    @Column(length = 150)
    private String tituloMaestria;

    @Column(length = 150)
    private String tituloDoctorado;

    @NotBlank(message = "La universidad de grado es obligatoria")
    @Column(nullable = false, length = 200)
    private String universidadGrado;

    @Column(length = 200)
    private String universidadMaestria;

    @Column(length = 200)
    private String universidadDoctorado;

    @NotNull(message = "El año de graduación es obligatorio")
    @Min(value = 1950, message = "El año de graduación debe ser mayor a 1950")
    @Max(value = 2025, message = "El año de graduación no puede ser futuro")
    @Column(nullable = false)
    private Integer anioGraduacion;

    @NotBlank(message = "El número de registro profesional es obligatorio")
    @Column(unique = true, nullable = false, length = 50)
    private String numeroRegistroProfesional;

    // === INFORMACIÓN LABORAL ===
    
    @NotBlank(message = "La categoría académica es obligatoria")
    @Column(nullable = false, length = 50)
    private String categoriaAcademica; // Auxiliar, Agregado, Principal, Titular

    @NotNull(message = "Los años de experiencia son obligatorios")
    @Min(value = 0, message = "Los años de experiencia deben ser positivos")
    @Column(nullable = false)
    private Integer anosExperiencia;

    @NotNull(message = "Las horas semanales son obligatorias")
    @Min(value = 4, message = "Mínimo 4 horas semanales")
    @Max(value = 40, message = "Máximo 40 horas semanales")
    @Column(nullable = false)
    private Integer horasSemanales;

    @NotBlank(message = "El área de especialización es obligatoria")
    @Column(nullable = false, length = 100)
    private String areaEspecializacion;

    @Column(columnDefinition = "TEXT")
    private String materiasImpartir; // Separadas por coma

    @NotNull(message = "El salario propuesto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El salario debe ser mayor a 0")
    @Column(nullable = false)
    private Double salarioPropuesto;

    // === ESTADO Y AUDITORÍA ===
    
    @NotNull
    @Column(nullable = false)
    private Boolean activo = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoContratacion estadoContratacion = EstadoContratacion.POSTULANTE;

    @Column(updatable = false)
    private LocalDate fechaPostulacion;

    private LocalDate fechaContratacion;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    // Firebase ID para sincronización
    @Column(unique = true)
    private String firebaseId;

    // === MÉTODOS DE AUDITORÍA ===
    
    @PrePersist
    protected void onCreate() {
        fechaPostulacion = LocalDate.now();
    }

    // === ENUM ESTADO CONTRATACIÓN ===
    
    public enum EstadoContratacion {
        POSTULANTE,
        EN_REVISION,
        APROBADO,
        RECHAZADO,
        CONTRATADO,
        INACTIVO
    }
    
    // === MÉTODOS AUXILIARES ===
    
    /**
     * Calcula la edad del profesor
     */
    public int calcularEdad() {
        return LocalDate.now().getYear() - fechaNacimiento.getYear();
    }
    
    /**
     * Verifica si tiene doctorado
     */
    public boolean tieneDoctorado() {
        return tituloDoctorado != null && !tituloDoctorado.isEmpty();
    }
    
    /**
     * Verifica si tiene maestría
     */
    public boolean tieneMaestria() {
        return tituloMaestria != null && !tituloMaestria.isEmpty();
    }
    
    /**
     * Retorna nombre completo
     */
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
}
