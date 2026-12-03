
package main;

import controllers.PrincipalController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class main extends Application{

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/Principal.fxml"));
        
        Parent root = loader.load();
        
        PrincipalController controller = loader.getController();
        
        controller.cargarDatos();
        
        Scene scene = new Scene(root);
        
        stage.setScene(scene);
        
        stage.setTitle("Sistema de Gestion de un Parque de Diversiones");
        
        stage.show();
    }
    
}
