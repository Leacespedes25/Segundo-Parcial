/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import excepciones.AtraccionExistenteException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import models.Atraccion;

/**
 *
 * @author leand
 */
public class GestorAtracciones {

    private List<Atraccion> atracciones = new ArrayList<>();

    public void agregarAtraccion(Atraccion atraccion) throws AtraccionExistenteException {
        List<Atraccion> listaCopia = listarAtracciones();
        if (!(listaCopia.contains(atraccion))) {
            listaCopia.add(atraccion);
        } else {
            throw new AtraccionExistenteException("La atraccion ya existe en la lista");
        }
        guardar(listaCopia);
    }

    public void modificarAtraccion(Atraccion atraccionAnterior, Atraccion atraccionNueva) throws IOException {
        if (atraccionAnterior.getIdAtraccion() != atraccionNueva.getIdAtraccion()) {
            throw new IllegalArgumentException();
        } else {
            List<Atraccion> listaCopia = listarAtracciones();
            int posicion = listaCopia.indexOf(atraccionAnterior);
            if (posicion != -1) {
                listaCopia.set(posicion, atraccionNueva);
                guardar(listaCopia);
            }
        }
    }
    
    public void eliminarAtraccion(Atraccion atraccion) throws IOException {
        List<Atraccion> listaCopia = listarAtracciones();
        listaCopia.remove(atraccion);
        guardar(listaCopia);
    }

    public List<Atraccion> listarAtracciones() {
        return new ArrayList<>(atracciones);
    }

    public void guardar(List<Atraccion> listaCopia) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("atracciones.bin"))) {
            out.writeObject(listaCopia);
        } catch (Exception e) {
        }
        atracciones = listaCopia;
    }

    public List<Atraccion> cargar() throws IOException, ClassNotFoundException {
        if (!new File("atracciones.bin").exists()) {
            return new ArrayList<>();
        } else {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("atracciones.bin"))) {
                return (List<Atraccion>) in.readObject();
            }
        }
    }
    public void cargarAtracciones() throws IOException, ClassNotFoundException{
        atracciones = cargar();
    }
    public double calcularTotalMantenimiento() {
        double total = 0;

        List<Atraccion> copia = listarAtracciones();

        for (Atraccion atraccion : copia) {
            total += atraccion.getCostoMantenimiento();
        }

        return total;
    }
    public void exportarAltaCapacidad() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("alta_capacidad.txt", false))) {
            for (Atraccion atraccion : atracciones) {
                if (atraccion.getCapacidadMaximaPersonas()> 50) {
                    bw.write(atraccion.toString());
                    bw.newLine();
                }
            }
        }
    }

}
