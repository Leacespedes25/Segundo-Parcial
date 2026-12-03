/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author leand
 */
public class AtraccionMecanica extends Atraccion{
    private double velocidadMaxima;

    public AtraccionMecanica( int IdAtraccion, String nombre, int capacidadMaximaPersonas, double costoMantenimiento, int anioDeInstalacion, Fabricante fabricanteAsociado,double velocidadMaxima) {
        super(IdAtraccion, nombre, capacidadMaximaPersonas, costoMantenimiento, anioDeInstalacion, fabricanteAsociado);
        this.velocidadMaxima = velocidadMaxima;
    }

    
    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + this.velocidadMaxima + " km/h";
    }
    
    
}
