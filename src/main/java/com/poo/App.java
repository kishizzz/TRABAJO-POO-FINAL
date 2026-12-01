package com.poo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Avion;
import com.poo.modelo.DatosIniciales;
import com.poo.modelo.Destino;
import com.poo.modelo.Vuelo;
import com.poo.vista.PantallaInicio;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        // Tipo nombreDeLaVariable = new Tipo();

        List<Destino> destinos = DatosIniciales.crearDestinos();
        List<Avion> aviones = DatosIniciales.crearAviones();
        List<Vuelo> vuelos = DatosIniciales.crearVuelos(destinos, aviones);
        ControladorAsistente controlador = new ControladorAsistente(vuelos, new ArrayList<>(), new ArrayList<>());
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