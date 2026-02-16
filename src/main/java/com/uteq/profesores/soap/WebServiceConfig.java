package com.uteq.profesores.soap;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

/**
 * Configuración de Spring Web Services (SOAP).
 * Configura el servlet, WSDL y esquema XSD.
 * 
 * WSDL disponible en: http://localhost:8080/ws/profesores.wsdl
 * Endpoint SOAP: http://localhost:8080/ws
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    /**
     * Configura el MessageDispatcherServlet para manejar peticiones SOAP
     * Este servlet intercepta todas las peticiones a /ws/*
     */
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    /**
     * Genera el WSDL automáticamente desde el XSD
     * 
     * Características del WSDL:
     * - Port Name: ProfesoresPort
     * - Location URI: http://localhost:8080/ws
     * - Target Namespace: http://uteq.com/profesores/soap
     * 
     * Operaciones disponibles:
     * 1. CalcularSalario - Calcula salario mensual docente
     * 2. ValidarCredenciales - Valida títulos académicos
     */
    @Bean(name = "profesores")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema profesoresSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        
        // Nombre del port en el WSDL
        wsdl11Definition.setPortTypeName("ProfesoresPort");
        
        // URL base donde se publicará el servicio
        wsdl11Definition.setLocationUri("/ws");
        
        // Namespace del servicio (debe coincidir con el XSD)
        wsdl11Definition.setTargetNamespace("http://uteq.com/profesores/soap");
        
        // Asociar el esquema XSD
        wsdl11Definition.setSchema(profesoresSchema);
        
        return wsdl11Definition;
    }

    /**
     * Carga el esquema XSD que define la estructura de los mensajes SOAP
     * Este archivo contiene la definición de:
     * - CalcularSalarioRequest/Response
     * - ValidarCredencialesRequest/Response
     */
    @Bean
    public XsdSchema profesoresSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/profesores.xsd"));
    }
}
