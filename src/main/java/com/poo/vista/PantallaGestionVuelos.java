package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.List;

import com.poo.App;
import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Avion;
import com.poo.modelo.Destino;
import com.poo.modelo.Vuelo;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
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
        listAvion.setPrefHeight(80);

        Label destinoNuevos = new Label("Destinos");
        ListView<String> listDestino = new ListView<>();
        for (Destino b : App.getDestinos()) {
            listDestino.getItems().add(b.getNombre());
        }
        listDestino.setPrefHeight(80);

        Label anoLabel = new Label("Año");
        TextField ano = new TextField();
        Label mesLabel = new Label("Mes");
        TextField mes = new TextField();
        Label diaLabel = new Label("Día");
        TextField dia = new TextField();
        Label horaLabel = new Label("Hora de salida");
        TextField hora = new TextField();
        Label minLabel = new Label("Minutos de salida");
        TextField minuto = new TextField();
        Label llegadaHoraLabel = new Label("Hora de llegada");
        TextField horaLlegada = new TextField();
        Label llegadaMinLabel = new Label("Minutos de llegada");
        TextField minLlegada = new TextField();

        Label estado = new Label();

        Button botonAgregar = new Button("Agregar vuelo extraordinario");
        botonAgregar.setOnAction(event -> {
            int selectAvion = listAvion.getSelectionModel().getSelectedIndex();
            int selectDestino = listDestino.getSelectionModel().getSelectedIndex();

            if (selectAvion < 0 || selectDestino < 0) {
                estado.setText("Elige un avión y un destino.");
                return;
            }

            Avion avionElegido = App.getAviones().get(selectAvion);
            Destino destinoElegido = App.getDestinos().get(selectDestino);

            try {
                int numAno = Integer.parseInt(ano.getText().trim());
                int numMes = Integer.parseInt(mes.getText().trim());
                int numDia = Integer.parseInt(dia.getText().trim());
                int numHora = Integer.parseInt(hora.getText().trim());
                int numMin = Integer.parseInt(minuto.getText().trim());
                int numHoraLlegada = Integer.parseInt(horaLlegada.getText().trim());
                int numMinLlegada = Integer.parseInt(minLlegada.getText().trim());

                LocalDateTime salida = LocalDateTime.of(numAno, numMes, numDia, numHora, numMin);
                LocalDateTime llegada = LocalDateTime.of(numAno, numMes, numDia, numHoraLlegada, numMinLlegada);

                if (!llegada.isAfter(salida)) {
                    estado.setText("La llegada debe ser después de la salida.");
                    return;
                }

                Vuelo nuevo = App.getControladorGerente()
                        .crearVueloExtraordinario(destinoElegido, avionElegido, salida, llegada);

                vuelosAhora.appendText(nuevo.getId() + " - " + nuevo.getDestino().getNombre()
                        + " - " + nuevo.getAvion().getTipoAvion()
                        + " - " + nuevo.getFechaSalida() + "\n");

                estado.setText("Vuelo " + nuevo.getId() + " agregado.");
                ano.clear();
                mes.clear();
                dia.clear();
                hora.clear();
                minuto.clear();
                horaLlegada.clear();
                minLlegada.clear();
            } catch (NumberFormatException e) {
                estado.setText("Fecha y hora deben ser números enteros.");
            } catch (DateTimeException e) {
                estado.setText("Fecha u hora inválida. Revise mes, día, hora y minutos.");
            }
        });

        root = new VBox(10);
        root.getChildren().addAll(
            mensajePrincipal, vuelosAhora, avionNuevos,
            listAvion, destinoNuevos, listDestino, anoLabel, ano, mesLabel,
            mes, diaLabel, dia, horaLabel, hora, minLabel, minuto,
            llegadaHoraLabel, horaLlegada, llegadaMinLabel, minLlegada,
            botonAgregar, estado, botonRetroceder);
    }

    public VBox getRoot(){
        return root;
    }
}