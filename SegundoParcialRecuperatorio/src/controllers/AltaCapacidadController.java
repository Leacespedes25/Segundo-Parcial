/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;

/**
 * FXML Controller class
 *
 * @author leand
 */
public class AltaCapacidadController implements Initializable {

    @FXML
    
    private TextArea txtAltaCapacidad;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    public void cargarAtraccionesAltaCapacidad() throws IOException {

        String contenido = "";
        String linea;

        try (BufferedReader br = new BufferedReader(
                new FileReader("alta_capacidad.txt"))) {

            while ((linea = br.readLine()) != null) {
                contenido += linea + "\n";
            }
        }

        txtAltaCapacidad.setText(contenido);
    }
}
