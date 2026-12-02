package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import com.poo.controlador.ControladorAsistente;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaAsistente {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaAsistente(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;
        
        Label mensajeSeleccion = new Label("Elija una acción.");

        Button gestionReservas = new Button("Gestionar Reservas");
        gestionReservas.setOnAction(event -> {
            PantallaGestionReservas seleccion = new PantallaGestionReservas(stage, controlador);
            stage.getScene().setRoot(seleccion.getRoot());
        });

        Button gestionClientes = new Button("Gestionar Clientes");
        gestionClientes.setOnAction(event -> {
            PantallaGestionClientes seleccion = new PantallaGestionClientes(stage, controlador);
            stage.getScene().setRoot(seleccion.getRoot());
        });

        Button consultarVuelos = new Button("Consultar vuelos");
        consultarVuelos.setOnAction(event -> {
            PantallaConsultarVuelos seleccion = new PantallaConsultarVuelos(stage, controlador);
            stage.getScene().setRoot(seleccion.getRoot());
        });

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaInicio retroceso = new PantallaInicio(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        
        root = new VBox(10);
        root.getChildren().addAll(mensajeSeleccion, gestionReservas, gestionClientes, consultarVuelos, botonRetroceder);
    }

    public VBox getRoot() {
        return root;
    }
}