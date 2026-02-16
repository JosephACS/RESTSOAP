package com.uteq.profesores.soap.gen;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "tituloGrado",
    "institucion",
    "anioGraduacion",
    "numeroRegistro"
})
@XmlRootElement(name = "ValidarCredencialesRequest", namespace = "http://uteq.com/profesores/soap")
public class ValidarCredencialesRequest {

    @XmlElement(namespace = "http://uteq.com/profesores/soap", required = true)
    protected String tituloGrado;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap", required = true)
    protected String institucion;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected int anioGraduacion;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap", required = true)
    protected String numeroRegistro;

    // Getters y Setters
    public String getTituloGrado() {
        return tituloGrado;
    }

    public void setTituloGrado(String value) {
        this.tituloGrado = value;
    }

    public String getInstitucion() {
        return institucion;
    }

    public void setInstitucion(String value) {
        this.institucion = value;
    }

    public int getAnioGraduacion() {
        return anioGraduacion;
    }

    public void setAnioGraduacion(int value) {
        this.anioGraduacion = value;
    }

    public String getNumeroRegistro() {
        return numeroRegistro;
    }

    public void setNumeroRegistro(String value) {
        this.numeroRegistro = value;
    }
}
