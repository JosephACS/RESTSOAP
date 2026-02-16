package com.uteq.profesores.soap;

import com.uteq.profesores.soap.gen.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

/**
 * Endpoint SOAP para servicios de profesores.
 * Expone operaciones de cálculo de salario y validación de credenciales.
 * 
 * @author Joseph Calderón
 * @version 1.0
 */
@Endpoint
@RequiredArgsConstructor
@Slf4j
public class SalarioEndpoint {

    private static final String NAMESPACE_URI = "http://uteq.com/profesores/soap";

    private final SalarioService salarioService;

    /**
     * Operación SOAP: CalcularSalario
     * Calcula el salario mensual de un profesor según su perfil
     * 
     * URL WSDL: http://localhost:8080/ws/profesores.wsdl
     * Endpoint: http://localhost:8080/ws
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CalcularSalarioRequest")
    @ResponsePayload
    public CalcularSalarioResponse calcularSalario(@RequestPayload CalcularSalarioRequest request) {
        
        log.info("SOAP Request - CalcularSalario");
        log.info("  Categoría: {}", request.getCategoriaAcademica());
        log.info("  Experiencia: {} años", request.getAnosExperiencia());
        log.info("  Horas: {}/semana", request.getHorasSemanales());
        log.info("  Doctorado: {}", request.isTieneDoctorado());
        log.info("  Maestría: {}", request.isTieneMaestria());

        // Llamar al servicio de cálculo
        SalarioService.ResultadoSalario resultado = salarioService.calcularSalario(
                request.getCategoriaAcademica(),
                request.getAnosExperiencia(),
                request.getHorasSemanales(),
                request.isTieneDoctorado(),
                request.isTieneMaestria()
        );

        // Construir respuesta SOAP
        CalcularSalarioResponse response = new CalcularSalarioResponse();
        response.setSalarioBase(resultado.salarioBase());
        response.setBonoExperiencia(resultado.bonoExperiencia());
        response.setBonoTitulo(resultado.bonoTitulo());
        response.setSalarioTotal(resultado.salarioTotal());
        response.setDetalleCalculo(resultado.detalleCalculo());

        log.info("SOAP Response - Salario Total: ${}", resultado.salarioTotal());

        return response;
    }

    /**
     * Operación SOAP: ValidarCredenciales
     * Valida las credenciales académicas de un profesor
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ValidarCredencialesRequest")
    @ResponsePayload
    public ValidarCredencialesResponse validarCredenciales(@RequestPayload ValidarCredencialesRequest request) {
        
        log.info("SOAP Request - ValidarCredenciales");
        log.info("  Título: {}", request.getTituloGrado());
        log.info("  Institución: {}", request.getInstitucion());
        log.info("  Año: {}", request.getAnioGraduacion());
        log.info("  Registro: {}", request.getNumeroRegistro());

        // Llamar al servicio de validación
        SalarioService.ResultadoValidacion resultado = salarioService.validarCredenciales(
                request.getTituloGrado(),
                request.getInstitucion(),
                request.getAnioGraduacion(),
                request.getNumeroRegistro()
        );

        // Construir respuesta SOAP
        ValidarCredencialesResponse response = new ValidarCredencialesResponse();
        response.setEsValido(resultado.esValido());
        response.setMensaje(resultado.mensaje());
        response.setCategoriaAsignada(resultado.categoriaAsignada());

        log.info("SOAP Response - Válido: {}, Categoría: {}", 
                resultado.esValido(), resultado.categoriaAsignada());

        return response;
    }
}
