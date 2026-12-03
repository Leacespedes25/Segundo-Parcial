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
public class Fabricante implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    private int id; 
    private String razonSocial;
    private String pais;
    private int anioFundacion;
    private String email;

    public Fabricante(int id, String razonSocial, String pais, int anioFundacion, String email) {
        this.id = id;
        this.razonSocial = razonSocial;
        this.pais = pais;
        this.anioFundacion = anioFundacion;
        this.email = email;
    }

    @Override
    public String toString() {
        return "ID fabricante: " + id + ", Razon social: " + razonSocial + ", Pais: " + pais + ", Anio fundacion: " + anioFundacion + ", Email: " + email;
    }
    
    
}
