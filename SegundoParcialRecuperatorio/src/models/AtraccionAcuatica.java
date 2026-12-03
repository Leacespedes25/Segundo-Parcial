/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author leand
 */
public class AtraccionAcuatica  extends Atraccion{
    private double profundidadMaxima;

    public AtraccionAcuatica(int IdAtraccion, String nombre, int capacidadMaximaPersonas, double costoMantenimiento, int anioDeInstalacion, Fabricante fabricanteAsociado,double profundidadMaxima) {
        super(IdAtraccion, nombre, capacidadMaximaPersonas, costoMantenimiento, anioDeInstalacion, fabricanteAsociado);
        this.profundidadMaxima = profundidadMaxima;
    }

    public double getProfundidadMaxima() {
        return profundidadMaxima;
    }

    public void setProfundidadMaxima(double profundidadMaxima) {
        this.profundidadMaxima = profundidadMaxima;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + this.profundidadMaxima + " metros";
    }
    
    
}
