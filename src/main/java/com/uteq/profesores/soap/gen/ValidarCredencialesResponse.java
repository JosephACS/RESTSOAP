package com.uteq.profesores.soap.gen;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "esValido",
    "mensaje",
    "categoriaAsignada"
})
@XmlRootElement(name = "ValidarCredencialesResponse", namespace = "http://uteq.com/profesores/soap")
public class ValidarCredencialesResponse {

    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected boolean esValido;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap", required = true)
    protected String mensaje;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap", required = true)
    protected String categoriaAsignada;

    // Getters y Setters
    public boolean isEsValido() {
        return esValido;
    }

    public void setEsValido(boolean value) {
        this.esValido = value;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String value) {
        this.mensaje = value;
    }

    public String getCategoriaAsignada() {
        return categoriaAsignada;
    }

    public void setCategoriaAsignada(String value) {
        this.categoriaAsignada = value;
    }
}
