package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import java.util.ArrayList;
import java.util.List;

import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Reserva;
import com.poo.modelo.Vuelo;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.poo.modelo.Persistencia;
import javafx.scene.control.TextFormatter;
public class PantallaVuelosAviones {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;
    private TableView<Reserva> tablaReservas;

    public PantallaVuelosAviones(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;

        Label mensajePrincipal = new Label("Gestión de destinos y aviones");

        TextArea vuelosDisponibles = new TextArea();
        vuelosDisponibles.setEditable(false);
        vuelosDisponibles.setPrefRowCount(3);
        vuelosDisponibles.setText("Clientes que ya pagaron un vuelo: " + controlador.contarClientesQuePagaron());

        
        tablaReservas = new TableView<>();
        tablaReservas.setPrefHeight(130);

        TableColumn<Reserva, String> columnaVuelo = new TableColumn<>("Vuelo");
        columnaVuelo.setCellValueFactory(new PropertyValueFactory<>("vueloMostrar"));
        TableColumn<Reserva, String> columnaCliente = new TableColumn<>("Cliente");
        columnaCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        TableColumn<Reserva, String> columnaEstado = new TableColumn<>("Estado");
        columnaEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        TableColumn<Reserva, Double> columnaPrecio = new TableColumn<>("Precio ($)");
        columnaPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        tablaReservas.getColumns().add(columnaVuelo);
        tablaReservas.getColumns().add(columnaCliente);
        tablaReservas.getColumns().add(columnaEstado);
        tablaReservas.getColumns().add(columnaPrecio);
        cargarReservas();

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaGerente retroceso = new PantallaGerente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });
        Label descuentos = new Label("Dar descuento a cliente");
        
        TextField descuento = new TextField();
        descuento.setPromptText("0-100%");
        descuento.setTextFormatter(new TextFormatter<String>(cambio -> {
            String nuevo = cambio.getControlNewText();
            if(nuevo.isEmpty()) {
                return cambio;
            }
            if (!nuevo.matches("\\d{1,3}")){
                return null;
            }
            if (Integer.parseInt(nuevo)>100){
                return null;
            }
            return cambio;
        }));

        Label estado = new Label();
        Button descontar = new Button("descontar porcentaje");
        descontar.setOnAction(event ->{
            Reserva seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
            if (seleccionada == null){
                estado.setText("selecciona una reserva");
                return;
            }
            if ("pagada".equals(seleccionada.getEstado())) {
                estado.setText("ya se pagó, no se puede aplicar descuento");
                return;
            }

            try {
                int porcentaje = Integer.parseInt(descuento.getText().trim());
                seleccionada.setDescuento(porcentaje /100.0);
                Persistencia.guardarReservas(controlador.getVuelos());
                cargarReservas();

                estado.setText("Descuento de "+ porcentaje +"%aplicado, nuevo precio: $"+controlador.cotizar(seleccionada));
                descuento.clear();
                                        
            } catch(NumberFormatException e) {
                estado.setText("Escribe el descuento en numeros.");
            }
        
        });
        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, vuelosDisponibles, tablaReservas,
            descuentos, descuento, descontar,estado, botonRetroceder);
    }

    private void cargarReservas(){
        List<Reserva> todas = new ArrayList<>();
        for (Vuelo v : controlador.getVuelos()) {
            todas.addAll(v.getReservas());
        }
        tablaReservas.getItems().setAll(todas);
    }

    public VBox getRoot(){
        return root;
    }
}