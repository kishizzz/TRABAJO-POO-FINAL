
package com.poo.vista;

import com.poo.controlador.ControladorAsistente;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.poo.App;
import com.poo.modelo.Vuelo;
import java.util.List;
import javafx.scene.control.TextArea;

public class PantallaConsultarVuelos {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaConsultarVuelos(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;

        Label mensajePrincipal = new Label("Vuelos.");
        Button botonConsultar = new Button("Ver vuelos a Cochamó"); //boton de prueba, destino fijo, pedirle a alonso q lo cambie 
        TextArea areaResultado = new TextArea();
        areaResultado.setEditable(false);

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, botonConsultar, areaResultado, botonRetroceder);
        botonConsultar.setOnAction(event -> {
            List<Vuelo> encontrados = controlador.consultarDisponibilidad(App.getDestinos().get(0), null);
            String texto = "";
            for (Vuelo v : encontrados) {
                texto = texto + v.getId() + " - " + v.getDestino().getNombre()
                + " - " + v.getAvion().getTipoAvion()
                + " - " + v.getFechaSalida() + "\n";
            }
            areaResultado.setText(texto);
        });
    }

    public VBox getRoot(){
        return root;
    }
}