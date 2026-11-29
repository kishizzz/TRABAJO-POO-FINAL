package com.poo;

import com.poo.vista.PantallaInicio;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        // Tipo nombreDeLaVariable = new Tipo();

        PantallaInicio inicio = new PantallaInicio(stage); // Llama a la pantalla
        Scene scene = new Scene(inicio.getRoot(), 500, 400);

        stage.setTitle("AeroChinquihue");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}