
package com.poo.vista;

import com.poo.controlador.ControladorAsistente;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaResumenVentas {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaResumenVentas(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;

        Label mensajePrincipal = new Label("Resumen de Ventas.");

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaGerente retroceso = new PantallaGerente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, botonRetroceder);
    }

    public VBox getRoot(){
        return root;
    }
}

