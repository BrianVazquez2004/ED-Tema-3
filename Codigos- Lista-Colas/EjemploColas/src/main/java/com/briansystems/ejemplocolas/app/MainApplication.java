package com.briansystems.ejemplocolas.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carga el FXML usando ruta absoluta desde raíz del classpath
        Parent root = FXMLLoader.load(getClass().getResource(
                "/com/briansystems/ejemplocolas/ui.fxml"
        ));
        Scene scene = new Scene(root, 600 , 400);
        primaryStage.setTitle("Demo Pila y Cola con JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
