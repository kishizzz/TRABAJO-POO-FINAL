
package com.poo.vista;

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaGestionClientes {
    private VBox root;
    private Stage stage;

    public PantallaGestionClientes(Stage stage){
        this.stage = stage;

        Label mensajePrincipal = new Label("Gestión de Clientes.");

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        Label nombreLabel = new Label("Nombre");
        TextField nombre = new TextField();
        CheckBox checkEmergencia = new CheckBox("Emergencia");

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, botonRetroceder, nombreLabel, nombre, checkEmergencia);
    }

    public VBox getRoot(){
        return root;
    }
}