package com.poo.vista;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaGerente {
    private VBox root;
    private Stage stage;

    public PantallaGerente(Stage stage){
        this.stage = stage;
        
        Label mensajeSeleccion = new Label("Elija una acción.");

        Button gestionVuelos = new Button("Gestionar Vuelos");
        gestionVuelos.setOnAction(event -> {
            PantallaGestionVuelos seleccion = new PantallaGestionVuelos(stage);
            stage.getScene().setRoot(seleccion.getRoot());
        });

        Button gestionDestinos = new Button("Gestionar Destinos y Aviones");
        gestionDestinos.setOnAction(event -> {
            PantallaVuelosAviones seleccion = new PantallaVuelosAviones(stage);
            stage.getScene().setRoot(seleccion.getRoot());
        });

        Button resumenVentas = new Button("Resumen de Ventas");
        resumenVentas.setOnAction(event -> {
            PantallaResumenVentas seleccion = new PantallaResumenVentas(stage);
            stage.getScene().setRoot(seleccion.getRoot());
        });

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaInicio retroceso = new PantallaInicio(stage);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        
        root = new VBox(10);
        root.getChildren().addAll(mensajeSeleccion, gestionVuelos, gestionDestinos, resumenVentas, botonRetroceder);
    }

    public VBox getRoot() {
        return root;
    }
}
