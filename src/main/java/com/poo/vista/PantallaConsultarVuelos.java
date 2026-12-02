package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

import com.poo.App;
import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Vuelo;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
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

        Label fechaLabel = new Label("Fecha (opcional)");
        DatePicker selectorFecha = new DatePicker();

        Label desdeLabel = new Label("Desde (opcional, formato HH:mm)");
        TextField campoDesde = new TextField();
        campoDesde.setPromptText("09:00");

        Label hastaLabel = new Label("Hasta (opcional, formato HH:mm)");
        TextField campoHasta = new TextField();
        campoHasta.setPromptText("12:00");

        TextArea areaResultado = new TextArea();
        areaResultado.setEditable(false);
        areaResultado.setText(armarTexto(App.getVuelos()));

        Button botonBuscar = new Button("Buscar");
        botonBuscar.setOnAction(event -> {
            LocalDate fecha = selectorFecha.getValue();

            // Sin fecha: muestra todos los vuelos
            if (fecha == null) {
                areaResultado.setText(armarTexto(App.getVuelos()));
                return;
            }

            try {
                LocalTime desde = LocalTime.MIN;
                LocalTime hasta = LocalTime.MAX;

                if (!campoDesde.getText().trim().isEmpty()) {
                    desde = LocalTime.parse(campoDesde.getText().trim());
                }
                if (!campoHasta.getText().trim().isEmpty()) {
                    hasta = LocalTime.parse(campoHasta.getText().trim());
                }

                List<Vuelo> encontrados = controlador.consultarPorFechaYHorario(fecha, desde, hasta);
                if (encontrados.isEmpty()) {
                    areaResultado.setText("No hay vuelos para ese día y horario.");
                } else {
                    areaResultado.setText(armarTexto(encontrados));
                }
            } catch (DateTimeParseException e) {
                new Alert(Alert.AlertType.ERROR, "La hora debe tener formato HH:mm, por ejemplo 09:30.").show();
            }
        });

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, fechaLabel, selectorFecha, desdeLabel, campoDesde,
            hastaLabel, campoHasta, botonBuscar, areaResultado, botonRetroceder);
    }

    private String armarTexto(List<Vuelo> vuelos){
        String texto = "";
        for (Vuelo v : vuelos) {
            texto = texto + v.getId() + " - " + v.getDestino().getNombre()
                + " - " + v.getAvion().getTipoAvion()
                + " - " + v.getFechaSalida() + "\n";
        }
        return texto;
    }

    public VBox getRoot(){
        return root;
    }
}