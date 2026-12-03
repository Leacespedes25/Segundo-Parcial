
package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Atraccion;
import models.AtraccionAcuatica;
import models.AtraccionMecanica;
import models.Fabricante;
import persistencia.CargarFabricantes;

    public class FormularioController implements Initializable {

        @FXML
        private TextField txtID, txtNombre, txtCapacidadMaxima, txtCosto, txtAnioInstalacion, txtVelocidadMaxima, txtProfundidadMaxima;
        @FXML
        private ComboBox<Fabricante> cmbFabricante;
        @FXML
        private ComboBox<String> cmbTipoAtraccion;
        @FXML
        private Button btnAceptar, btnCancelar;

        private Atraccion atraccion;
        private boolean confirmado;
        private int idAtraccion;
        private int capacidadMaximaPersonas;
        private double costoMantenimiento;
        private int anioDeInstalacion;
        private double velocidadMaxima;
        private double profundidadMaxima;

        public Atraccion getAtraccion() {
            return atraccion;
        }

        public boolean isConfirmado() {
            return confirmado;
        }

        public void setAtraccion(Atraccion atraccion) {
            this.atraccion = atraccion;
            if (atraccion != null) {
                this.txtID.setText(String.valueOf(atraccion.getIdAtraccion()));
                this.txtNombre.setText(atraccion.getNombre());
                this.txtCapacidadMaxima.setText(String.valueOf(atraccion.getCapacidadMaximaPersonas()));
                this.txtCosto.setText(String.valueOf(atraccion.getCostoMantenimiento()));
                this.txtAnioInstalacion.setText(String.valueOf(atraccion.getAnioDeInstalacion()));
                cmbFabricante.setValue(atraccion.getFabricanteAsociado());
                this.txtID.setDisable(true);
                
                if (atraccion instanceof AtraccionAcuatica) {
                    AtraccionAcuatica atraccionAcuatica = (AtraccionAcuatica) atraccion;
                    this.txtProfundidadMaxima.setText(String.valueOf(atraccionAcuatica.getProfundidadMaxima()));
                    txtProfundidadMaxima.setDisable(false);
                    txtVelocidadMaxima.clear();
                    txtVelocidadMaxima.setDisable(true);
                } else {
                    AtraccionMecanica atraccionMecanica = (AtraccionMecanica) atraccion;
                    this.txtVelocidadMaxima.setText(String.valueOf(atraccionMecanica.getVelocidadMaxima()));
                    txtVelocidadMaxima.setDisable(false);
                    txtProfundidadMaxima.clear();
                    txtProfundidadMaxima.setDisable(true);
                }
            } else {
                this.txtID.clear();
                this.txtID.setDisable(false);
            }
        }

        @Override
        public void initialize(URL url, ResourceBundle rb) {
            try {
                cmbFabricante.getItems().addAll(CargarFabricantes.cargar());
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
            cmbTipoAtraccion.getItems().addAll("Acuatica", "Mecanica");
        }

        public void aceptar() {
            if (this.txtID.getText().trim().isEmpty() || this.txtNombre.getText().trim().isEmpty() || this.txtCapacidadMaxima.getText().trim().isEmpty() || this.txtCosto.getText().trim().isEmpty() || this.txtAnioInstalacion.getText().trim().isEmpty()) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Validacion");
                alerta.setHeaderText("Campos incompletos");
                alerta.setContentText("Todos los campos obligatorios deben estar completos.");
                alerta.showAndWait();

                return;

            }
            if (cmbTipoAtraccion.getValue() == null || cmbFabricante.getValue() == null) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Validacion");
                alerta.setHeaderText("Selección incompleta");
                alerta.setContentText("Seleccioná un tipo de atraccion y un fabricante asociado.");
                alerta.showAndWait();

                return;

            }
            String nombre = this.txtNombre.getText();
            Fabricante fabricante = cmbFabricante.getValue();
            String tipoAtraccion = cmbTipoAtraccion.getValue();
            try {
                idAtraccion = Integer.parseInt(txtID.getText().trim());
                capacidadMaximaPersonas = Integer.parseInt(txtCapacidadMaxima.getText().trim());
                costoMantenimiento = Double.parseDouble(txtCosto.getText().trim());
                anioDeInstalacion = Integer.parseInt(txtAnioInstalacion.getText().trim());
                if ("Acuatica".equals(tipoAtraccion)) {
                    profundidadMaxima = Double.parseDouble(txtProfundidadMaxima.getText().trim());
                }
                if("Mecanica".equals(tipoAtraccion)){
                    velocidadMaxima = Double.parseDouble(txtVelocidadMaxima.getText().trim());
                }
            } catch (NumberFormatException e) {
                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setTitle("Validación");
                alerta.setHeaderText("Error en los datos");
                alerta.setContentText("Ingresá valores numéricos válidos.");
                alerta.showAndWait();
                return;
            }
            if(tipoAtraccion.equals("Acuatica")) {
                atraccion = new AtraccionAcuatica(idAtraccion, nombre, capacidadMaximaPersonas, costoMantenimiento, anioDeInstalacion, fabricante, profundidadMaxima);
            }else{
                atraccion = new AtraccionMecanica(idAtraccion, nombre, capacidadMaximaPersonas, costoMantenimiento, anioDeInstalacion, fabricante, velocidadMaxima);
            }
             this.confirmado = true;
        this.cerrarVentana();
        }
            public void cancelar() {
        this.confirmado = false;
        this.cerrarVentana();
    }
      public void cerrarVentana() {
        Stage stage = (Stage) this.btnAceptar.getScene().getWindow();

        stage.close();
    }
      @FXML
    private void cambiarTipoAtraccion() {
        String tipo = cmbTipoAtraccion.getValue();

        if (tipo == null) {
            return;
        }

        if (tipo.equals("Acuatica")) {
            txtProfundidadMaxima.setDisable(false);
            txtVelocidadMaxima.setDisable(true);
        } else {
            txtProfundidadMaxima.setDisable(true);
            txtVelocidadMaxima.setDisable(false);
        }
    }
}
