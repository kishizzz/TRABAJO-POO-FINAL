
package com.poo.vista;

import java.util.List;

import com.poo.App;
import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Vuelo;
import com.poo.modelo.Avion;
import com.poo.modelo.Destino;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaGestionVuelos {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaGestionVuelos(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;

        Label mensajePrincipal = new Label("Gestión de vuelos.");
        TextArea vuelosAhora = new TextArea();
        vuelosAhora.setEditable(false);
        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaGerente retroceso = new PantallaGerente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });
        List<Vuelo> encontrados = App.getVuelos();
            String texto = "";
            for (Vuelo v : encontrados) {
                texto = texto + v.getId() + " - " + v.getDestino().getNombre()
                + " - " + v.getAvion().getTipoAvion()
                + " - " + v.getFechaSalida() + "\n";
            }
            vuelosAhora.setText(texto);

        Label avionNuevos = new Label("Crear vuelo extraordinario: Avión");
            ListView<String> listAvion = new ListView<>();
            for (Avion a : App.getAviones()) {
                listAvion.getItems().add(a.getTipoAvion().trim());
            }
        Label destinoNuevos = new Label(("Destinos"));
            ListView <String> listDestino = new ListView<>();
            for (Destino b : App.getDestinos()){
                listDestino.getItems().add(b.getNombre());
            }
        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal,vuelosAhora,avionNuevos,listAvion,destinoNuevos,listDestino,botonRetroceder);
    }

    public VBox getRoot(){
        return root;
    }
}
