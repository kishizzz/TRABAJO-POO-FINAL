
package com.poo.vista;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaResumenVentas {
    private VBox root;
    private Stage stage;

    public PantallaResumenVentas(Stage stage){
        this.stage = stage;

        Label mensajePrincipal = new Label("Resumen de Ventas.");

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaGerente retroceso = new PantallaGerente(stage);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, botonRetroceder);
    }

    public VBox getRoot(){
        return root;
    }
}

