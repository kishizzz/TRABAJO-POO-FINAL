package com.poo;

import java.util.ArrayList;

import com.poo.controlador.ControladorAsistente;
import com.poo.vista.PantallaInicio;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        // Tipo nombreDeLaVariable = new Tipo();

        ControladorAsistente controlador = new ControladorAsistente(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        PantallaInicio inicio = new PantallaInicio(stage, controlador);
        Scene scene = new Scene(inicio.getRoot(), 500, 400);

        stage.setTitle("AeroChinquihue");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}