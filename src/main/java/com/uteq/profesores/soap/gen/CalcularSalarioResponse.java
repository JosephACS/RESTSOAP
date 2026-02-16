package com.uteq.profesores.soap.gen;

import jakarta.xml.bind.annotation.*;

/**
 * Clase generada desde XSD para respuesta de cálculo de salario SOAP
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "salarioBase",
    "bonoExperiencia",
    "bonoTitulo",
    "salarioTotal",
    "detalleCalculo"
})
@XmlRootElement(name = "CalcularSalarioResponse", namespace = "http://uteq.com/profesores/soap")
public class CalcularSalarioResponse {

    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected double salarioBase;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected double bonoExperiencia;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected double bonoTitulo;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap")
    protected double salarioTotal;
    
    @XmlElement(namespace = "http://uteq.com/profesores/soap", required = true)
    protected String detalleCalculo;

    // Getters y Setters
    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double value) {
        this.salarioBase = value;
    }

    public double getBonoExperiencia() {
        return bonoExperiencia;
    }

    public void setBonoExperiencia(double value) {
        this.bonoExperiencia = value;
    }

    public double getBonoTitulo() {
        return bonoTitulo;
    }

    public void setBonoTitulo(double value) {
        this.bonoTitulo = value;
    }

    public double getSalarioTotal() {
        return salarioTotal;
    }

    public void setSalarioTotal(double value) {
        this.salarioTotal = value;
    }

    public String getDetalleCalculo() {
        return detalleCalculo;
    }

    public void setDetalleCalculo(String value) {
        this.detalleCalculo = value;
    }
}
