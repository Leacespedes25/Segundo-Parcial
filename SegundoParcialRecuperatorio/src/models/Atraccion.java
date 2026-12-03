/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.io.Serializable;

/**
 *
 * @author leand
 */
public class Atraccion implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private int IdAtraccion;
    private String nombre;
    private int capacidadMaximaPersonas;
    private double costoMantenimiento;
    private int anioDeInstalacion;
    private Fabricante fabricanteAsociado;

    public Atraccion(int IdAtraccion, String nombre, int capacidadMaximaPersonas, double costoMantenimiento, int anioDeInstalacion, Fabricante fabricanteAsociado) {
        this.IdAtraccion = IdAtraccion;
        this.nombre = nombre;
        this.capacidadMaximaPersonas = capacidadMaximaPersonas;
        this.costoMantenimiento = costoMantenimiento;
        this.anioDeInstalacion = anioDeInstalacion;
        this.fabricanteAsociado = fabricanteAsociado;
    }

    public int getIdAtraccion() {
        return IdAtraccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidadMaximaPersonas() {
        return capacidadMaximaPersonas;
    }

    public void setCapacidadMaximaPersonas(int capacidadMaximaPersonas) {
        this.capacidadMaximaPersonas = capacidadMaximaPersonas;
    }

    public double getCostoMantenimiento() {
        return costoMantenimiento;
    }

    public void setCostoMantenimiento(double costoMantenimiento) {
        this.costoMantenimiento = costoMantenimiento;
    }

    public int getAnioDeInstalacion() {
        return anioDeInstalacion;
    }

    public void setAnioDeInstalacion(int anioDeInstalacion) {
        this.anioDeInstalacion = anioDeInstalacion;
    }

    public Fabricante getFabricanteAsociado() {
        return fabricanteAsociado;
    }

    public void setFabricanteAsociado(Fabricante fabricanteAsociado) {
        this.fabricanteAsociado = fabricanteAsociado;
    }

    @Override
    public String toString() {
        return "Atraccion ID: " + IdAtraccion + ", Nombre: " + nombre + ", Capacidad Maxima de personas: " + capacidadMaximaPersonas + ", Costo: " + costoMantenimiento + ", Anio de instalacion: " + anioDeInstalacion + ", Fabricante asociado: " + fabricanteAsociado;
    }
    
    
}
