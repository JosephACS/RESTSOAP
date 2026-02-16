package com.uteq.profesores.soap.gen;

import jakarta.xml.bind.annotation.*;

/**
 * Clase generada desde XSD para solicitud de cálculo de salario SOAP
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "categoriaAcademica",
    "anosExperiencia",
    "horasSemanales",
    "tieneDoctorado",
    "tieneMaestria"
})
@XmlRootElement(name = "CalcularSalarioRequest", namespace = "http://uteq.com/profesores/soap")
public class CalcularSalarioRequest {

    @XmlElement(namespace = "http://uteq.com/profesores/soap", required = true)
    protected String categoriaAcademica;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected int anosExperiencia;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected int horasSemanales;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected boolean tieneDoctorado;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected boolean tieneMaestria;

    // Getters y Setters
    public String getCategoriaAcademica() {
        return categoriaAcademica;
    }

    public void setCategoriaAcademica(String value) {
        this.categoriaAcademica = value;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int value) {
        this.anosExperiencia = value;
    }

    public int getHorasSemanales() {
        return horasSemanales;
    }

    public void setHorasSemanales(int value) {
        this.horasSemanales = value;
    }

    public boolean isTieneDoctorado() {
        return tieneDoctorado;
    }

    public void setTieneDoctorado(boolean value) {
        this.tieneDoctorado = value;
    }

    public boolean isTieneMaestria() {
        return tieneMaestria;
    }

    public void setTieneMaestria(boolean value) {
        this.tieneMaestria = value;
    }
}
