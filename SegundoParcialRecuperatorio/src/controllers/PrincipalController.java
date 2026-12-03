
package controllers;

import excepciones.AtraccionExistenteException;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Atraccion;
import persistencia.GestorAtracciones;

public class PrincipalController implements Initializable {
    
    @FXML
    private Button  btnAgregar,btnModificar,btnEliminar;
    @FXML
    private ListView<Atraccion> listViewAtracciones;
       
    GestorAtracciones gestor = new GestorAtracciones();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        actualizarListView();
    }    
    public void agregar(){
        try {
            this.abrirFormulario(null);
        } catch (IOException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
    public void modificar(){
        Atraccion seleccionado = this.listViewAtracciones.getSelectionModel().getSelectedItem();
        
        if(seleccionado != null){
            try {
                this.abrirFormulario(seleccionado);
            } catch (IOException e) {
                System.out.println("Error:" + e.getMessage());
            }
            }
    }
    public void eliminar(){
        Atraccion seleccionado = this.listViewAtracciones.getSelectionModel().getSelectedItem();
        
         if(seleccionado != null){
                    Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
                    alerta.setTitle("Confirmar eliminacion de mision");
                    alerta.setHeaderText("Estas seguro que desea eliminar la mision?");
                    alerta.setContentText(seleccionado.toString());
                    
                    Optional<ButtonType> resultado = alerta.showAndWait();
                    
                    if(resultado.isPresent() && resultado.get() == ButtonType.OK){
                        try {
                            gestor.eliminarAtraccion(seleccionado);
                                actualizarListView();
                        } catch (IOException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                }
    }
    
    public void abrirFormulario(Atraccion atraccionOriginal) throws IOException {
         FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/Formulario.fxml"));

        Parent root = loader.load();

        FormularioController controller = loader.getController();

        controller.setAtraccion(atraccionOriginal);

        Scene scene = new Scene(root);

        Stage stage = new Stage();

        stage.initModality(Modality.APPLICATION_MODAL);

        stage.setScene(scene);

        stage.showAndWait();

        Atraccion atraccionResultado = controller.getAtraccion();
         if (atraccionResultado != null) {
            if (atraccionOriginal == null) {
                try {
                    gestor.agregarAtraccion(atraccionResultado);
                    this.actualizarListView();
                } catch (AtraccionExistenteException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else {
                try {
                    gestor.modificarAtraccion(atraccionOriginal, atraccionResultado);
                    this.actualizarListView();
                } catch (IOException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
        public void cargarDatos(){
            try {
            gestor.cargarAtracciones();
            actualizarListView();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        }
    public void actualizarListView(){
         this.listViewAtracciones.getItems().clear();
        this.listViewAtracciones.getItems().setAll(gestor.listarAtracciones());
    }
    public void calcularTotal(){
        double total = gestor.calcularTotalMantenimiento();

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Mensaje");
        alerta.setHeaderText("Total de los mantenimientos");
        alerta.setContentText("El costo total de mantenimiento es de: $" + total);
        alerta.showAndWait();
    }
    
    public void verAltaCapacidad(){
        try {
             gestor.exportarAltaCapacidad();
             
             FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/AltaCapacidad.fxml"));
             
             Parent root = loader.load();
             
             AltaCapacidadController controllerdos = loader.getController();
            
             controllerdos.cargarAtraccionesAltaCapacidad();
             
             Stage stage = new Stage();
            stage.setTitle("Misiones de alto presupuesto");
            stage.setScene(new Scene(root));
            stage.show();
             
             
        } catch (IOException e) {
            System.out.println("Error: "+ e.getMessage());
        }

    }
    
    
}
