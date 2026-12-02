package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import com.poo.controlador.ControladorAsistente;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaInicio {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaInicio(Stage stage, ControladorAsistente controlador) {
        this.stage = stage;
        this.controlador = controlador;
        
        Label mensajeBienvenida = new Label("Bienvenido a Aerochinquihue, elija su rol.");

        Button botonAsistente = new Button("Asistente");
        botonAsistente.setOnAction(event -> {
            PantallaAsistente seleccionAsistente = new PantallaAsistente(stage, controlador); // Crea la pantalla
            stage.getScene().setRoot(seleccionAsistente.getRoot()); // Muestra el contenido de la pantalla creada
        });

        Button botonGerente = new Button("Gerente");
        botonGerente.setOnAction(event -> {
            PantallaGerente seleccionGerente = new PantallaGerente(stage, controlador);
            stage.getScene().setRoot(seleccionGerente.getRoot());
        });

        Button botonSalir = new Button("Salir");
        botonSalir.setOnAction(event -> {Platform.exit();}); // Asigna que hace botonSalir

        root = new VBox(10);
        root.getChildren().addAll(mensajeBienvenida, botonAsistente, botonGerente, botonSalir);

    }
    public VBox getRoot() {
        return root;
    }
    
}
