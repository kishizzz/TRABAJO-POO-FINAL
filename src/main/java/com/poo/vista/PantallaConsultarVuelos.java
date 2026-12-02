
package com.poo.vista;

import java.util.List;

import com.poo.App;
import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Vuelo;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaConsultarVuelos {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaConsultarVuelos(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;

        Label mensajePrincipal = new Label("Vuelos.");
        TextArea areaResultado = new TextArea();
        areaResultado.setEditable(false);

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });
        List<Vuelo> encontrados = App.getVuelos();
            String texto = "";
            for (Vuelo v : encontrados) {
                texto = texto + v.getId() + " - " + v.getDestino().getNombre()
                + " - " + v.getAvion().getTipoAvion()
                + " - " + v.getFechaSalida() + "\n";
            }
            areaResultado.setText(texto);
        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, areaResultado, botonRetroceder);
        
    }

    public VBox getRoot(){
        return root;
    }
}