package com.uteq.profesores;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Clase principal de la aplicación Sistema de Contratación de Profesores.
 * 
 * Implementa servicios web REST y SOAP para la gestión de profesores universitarios.
 * Integra Firebase para sincronización en la nube.
 * 
 * Servicios expuestos:
 * - REST API: http://localhost:8080/api/profesores
 * - SOAP WSDL: http://localhost:8080/ws/profesores.wsdl
 * - SOAP Endpoint: http://localhost:8080/ws
 * 
 * @author Joseph Calderón Saltos
 * @university Universidad Técnica Estatal de Quevedo
 * @subject Aplicaciones Web
 * @professor Ing. Guerrero Ulloa Gleiston Ciceron
 * @version 1.0
 * @date Mayo 2025
 */
@SpringBootApplication
@Slf4j
public class SistemaProfesoresApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaProfesoresApplication.class, args);
        
        log.info("╔═══════════════════════════════════════════════════════════════╗");
        log.info("║                                                               ║");
        log.info("║   SISTEMA DE CONTRATACIÓN DE PROFESORES - UTEQ               ║");
        log.info("║   Implementación REST y SOAP                                  ║");
        log.info("║                                                               ║");
        log.info("╚═══════════════════════════════════════════════════════════════╝");
        log.info("");
        log.info("🚀 Aplicación iniciada correctamente");
        log.info("");
        log.info("📡 Servicios disponibles:");
        log.info("   REST API Base:     http://localhost:8080/api/profesores");
        log.info("   SOAP WSDL:         http://localhost:8080/ws/profesores.wsdl");
        log.info("   SOAP Endpoint:     http://localhost:8080/ws");
        log.info("");
        log.info("📚 Endpoints REST disponibles:");
        log.info("   GET    /api/profesores              - Obtener todos");
        log.info("   GET    /api/profesores/{id}         - Obtener por ID");
        log.info("   GET    /api/profesores/activos      - Obtener activos");
        log.info("   GET    /api/profesores/cedula/{cedula}");
        log.info("   GET    /api/profesores/estado/{estado}");
        log.info("   GET    /api/profesores/categoria/{categoria}");
        log.info("   GET    /api/profesores/buscar?termino=");
        log.info("   GET    /api/profesores/estadisticas");
        log.info("   POST   /api/profesores              - Crear nuevo");
        log.info("   PUT    /api/profesores/{id}         - Actualizar");
        log.info("   PATCH  /api/profesores/{id}/estado  - Cambiar estado");
        log.info("   DELETE /api/profesores/{id}/desactivar");
        log.info("   DELETE /api/profesores/{id}         - Eliminar");
        log.info("");
        log.info("🧼 Operaciones SOAP disponibles:");
        log.info("   • CalcularSalario - Calcula salario mensual docente");
        log.info("   • ValidarCredenciales - Valida títulos académicos");
        log.info("");
        log.info("🔗 Documentación:");
        log.info("   Postman Collection disponible para pruebas");
        log.info("");
        log.info("═══════════════════════════════════════════════════════════════");
    }

    /**
     * Configuración de CORS para permitir peticiones desde cualquier origen
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}
