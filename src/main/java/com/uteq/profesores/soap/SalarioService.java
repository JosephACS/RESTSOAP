package com.uteq.profesores.soap;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Servicio que implementa la lógica de negocio para cálculo de salarios docentes.
 * Utiliza baremo académico ecuatoriano.
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@Service
@Slf4j
public class SalarioService {

    // Salarios base por categoría (en dólares mensuales)
    private static final double SALARIO_AUXILIAR = 1200.00;
    private static final double SALARIO_AGREGADO = 1800.00;
    private static final double SALARIO_PRINCIPAL = 2500.00;
    private static final double SALARIO_TITULAR = 3200.00;

    // Bonos
    private static final double BONO_EXPERIENCIA_POR_ANO = 50.00; // $50 por año de experiencia
    private static final double BONO_MAESTRIA = 300.00;
    private static final double BONO_DOCTORADO = 600.00;
    private static final double FACTOR_HORA = 1.25; // Factor por hora adicional

    /**
     * Calcula el salario total de un profesor basado en su perfil académico
     * 
     * @param categoriaAcademica Categoría: Auxiliar, Agregado, Principal, Titular
     * @param anosExperiencia Años de experiencia docente
     * @param horasSemanales Carga horaria semanal
     * @param tieneDoctorado Si posee título de doctorado
     * @param tieneMaestria Si posee título de maestría
     * @return Resultado del cálculo con desglose
     */
    public ResultadoSalario calcularSalario(
            String categoriaAcademica,
            int anosExperiencia,
            int horasSemanales,
            boolean tieneDoctorado,
            boolean tieneMaestria) {

        log.info("Calculando salario para categoría: {}, experiencia: {} años, horas: {}", 
                categoriaAcademica, anosExperiencia, horasSemanales);

        // 1. Determinar salario base según categoría
        double salarioBase = obtenerSalarioBase(categoriaAcademica);

        // 2. Calcular bono por experiencia
        double bonoExperiencia = anosExperiencia * BONO_EXPERIENCIA_POR_ANO;

        // 3. Calcular bono por títulos
        double bonoTitulo = 0.0;
        if (tieneDoctorado) {
            bonoTitulo += BONO_DOCTORADO;
        }
        if (tieneMaestria) {
            bonoTitulo += BONO_MAESTRIA;
        }

        // 4. Ajustar por carga horaria (si supera 20 horas)
        double ajusteHorario = 0.0;
        if (horasSemanales > 20) {
            int horasExtra = horasSemanales - 20;
            ajusteHorario = horasExtra * FACTOR_HORA * 40; // Aproximadamente por mes
        }

        // 5. Calcular salario total
        double salarioTotal = salarioBase + bonoExperiencia + bonoTitulo + ajusteHorario;

        // 6. Generar detalle del cálculo
        StringBuilder detalle = new StringBuilder();
        detalle.append(String.format("Salario Base (%s): $%.2f\n", categoriaAcademica, salarioBase));
        detalle.append(String.format("+ Bono Experiencia (%d años x $%.2f): $%.2f\n", 
                anosExperiencia, BONO_EXPERIENCIA_POR_ANO, bonoExperiencia));
        
        if (tieneMaestria) {
            detalle.append(String.format("+ Bono Maestría: $%.2f\n", BONO_MAESTRIA));
        }
        if (tieneDoctorado) {
            detalle.append(String.format("+ Bono Doctorado: $%.2f\n", BONO_DOCTORADO));
        }
        if (ajusteHorario > 0) {
            detalle.append(String.format("+ Ajuste Horario (%d horas extra): $%.2f\n", 
                    horasSemanales - 20, ajusteHorario));
        }
        detalle.append(String.format("= Salario Total Mensual: $%.2f", salarioTotal));

        log.info("Salario calculado: ${}", salarioTotal);

        return new ResultadoSalario(
                salarioBase,
                bonoExperiencia,
                bonoTitulo + ajusteHorario,
                salarioTotal,
                detalle.toString()
        );
    }

    /**
     * Valida credenciales académicas de un profesor
     * 
     * @param tituloGrado Título de tercer nivel
     * @param institucion Universidad emisora
     * @param anioGraduacion Año de graduación
     * @param numeroRegistro Número de registro profesional
     * @return Resultado de la validación
     */
    public ResultadoValidacion validarCredenciales(
            String tituloGrado,
            String institucion,
            int anioGraduacion,
            String numeroRegistro) {

        log.info("Validando credenciales: {} de {}, año {}", tituloGrado, institucion, anioGraduacion);

        boolean esValido = true;
        String mensaje = "Credenciales válidas";
        String categoriaAsignada = "Auxiliar"; // Categoría por defecto

        // 1. Validar año de graduación
        int anioActual = java.time.Year.now().getValue();
        if (anioGraduacion < 1950 || anioGraduacion > anioActual) {
            esValido = false;
            mensaje = "Año de graduación inválido";
            categoriaAsignada = "NO_APLICA";
            return new ResultadoValidacion(esValido, mensaje, categoriaAsignada);
        }

        // 2. Validar formato de número de registro (ejemplo: debe tener al menos 5 caracteres)
        if (numeroRegistro == null || numeroRegistro.length() < 5) {
            esValido = false;
            mensaje = "Número de registro inválido";
            categoriaAsignada = "NO_APLICA";
            return new ResultadoValidacion(esValido, mensaje, categoriaAsignada);
        }

        // 3. Calcular años de experiencia potencial
        int anosExperiencia = anioActual - anioGraduacion;

        // 4. Asignar categoría según años de experiencia
        if (anosExperiencia >= 15) {
            categoriaAsignada = "Titular";
            mensaje = "Credenciales válidas. Cumple requisitos para Profesor Titular";
        } else if (anosExperiencia >= 10) {
            categoriaAsignada = "Principal";
            mensaje = "Credenciales válidas. Cumple requisitos para Profesor Principal";
        } else if (anosExperiencia >= 5) {
            categoriaAsignada = "Agregado";
            mensaje = "Credenciales válidas. Cumple requisitos para Profesor Agregado";
        } else {
            categoriaAsignada = "Auxiliar";
            mensaje = "Credenciales válidas. Cumple requisitos para Profesor Auxiliar";
        }

        // 5. Validaciones adicionales de instituciones reconocidas (simulado)
        if (institucion.toLowerCase().contains("uteq") ||
            institucion.toLowerCase().contains("espol") ||
            institucion.toLowerCase().contains("udla") ||
            institucion.toLowerCase().contains("pontificia")) {
            log.info("Institución reconocida: {}", institucion);
        }

        log.info("Resultado validación: {} - Categoría: {}", esValido, categoriaAsignada);

        return new ResultadoValidacion(esValido, mensaje, categoriaAsignada);
    }

    /**
     * Obtiene el salario base según la categoría académica
     */
    private double obtenerSalarioBase(String categoria) {
        return switch (categoria.toUpperCase()) {
            case "AUXILIAR" -> SALARIO_AUXILIAR;
            case "AGREGADO" -> SALARIO_AGREGADO;
            case "PRINCIPAL" -> SALARIO_PRINCIPAL;
            case "TITULAR" -> SALARIO_TITULAR;
            default -> {
                log.warn("Categoría desconocida: {}. Usando salario Auxiliar", categoria);
                yield SALARIO_AUXILIAR;
            }
        };
    }

    /**
     * Record para resultado de cálculo de salario
     */
    public record ResultadoSalario(
            double salarioBase,
            double bonoExperiencia,
            double bonoTitulo,
            double salarioTotal,
            String detalleCalculo
    ) {}

    /**
     * Record para resultado de validación
     */
    public record ResultadoValidacion(
            boolean esValido,
            String mensaje,
            String categoriaAsignada
    ) {}
}
