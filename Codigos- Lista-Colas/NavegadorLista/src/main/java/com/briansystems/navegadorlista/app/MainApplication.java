package com.briansystems.navegadorlista.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/briansystems/navegadorlista/NavegadorView.fxml")
        );

        Scene scene = new Scene(loader.load());
        stage.setTitle("Navegador Lista");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
