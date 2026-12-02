
package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import com.poo.controlador.ControladorAsistente;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.time.LocalDateTime;
import java.util.List;
import com.poo.App;
import com.poo.modelo.Venta;
import javafx.scene.control.TextArea;

public class PantallaResumenVentas {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaResumenVentas(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;

        Label mensajePrincipal = new Label("Resumen de Ventas.");
        Button botonVer = new Button("Ver ventas de hoy");
        TextArea areaResultado = new TextArea();
        areaResultado.setEditable(false);
        botonVer.setOnAction(event -> {
            List<Venta> ventas = App.getControladorGerente().verResumenVentas(LocalDateTime.now());
            String texto = "";
            double total = 0;
            for (Venta v : ventas) {
                texto = texto + v.getId() + " - " + v.getFecha()
                + " - " + v.getMedioPago()
                + " - $" + v.getMonto() + "\n";
                total = total + v.getMonto();
            }
            texto = texto + "\nTotal vendido: $" + total;
            areaResultado.setText(texto);
        });

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaGerente retroceso = new PantallaGerente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, botonVer, areaResultado, botonRetroceder);
    }

    public VBox getRoot(){
        return root;
    }
}

