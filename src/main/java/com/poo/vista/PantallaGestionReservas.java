
package com.poo.vista;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaGestionReservas {
    private VBox root;
    private Stage stage;

    public PantallaGestionReservas(Stage stage){
        this.stage = stage;

        Label mensajePrincipal = new Label("Gestión de reservas.");

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, botonRetroceder);
    }

    public VBox getRoot(){
        return root;
    }
}