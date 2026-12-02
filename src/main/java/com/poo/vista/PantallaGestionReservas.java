package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Cliente;
import com.poo.modelo.Reserva;
import com.poo.modelo.Vuelo;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.CheckBox;

public class PantallaGestionReservas {
    private VBox root;
    private ControladorAsistente controlador;
    private TableView<Reserva> tablaReservas;

    public PantallaGestionReservas(Stage stage, ControladorAsistente controlador){
        this.controlador = controlador;
        Label mensajePrincipal = new Label("Gestión de reservas.");
        Label mensajeEstado = new Label("");

        ComboBox<String> comboCliente = new ComboBox<>();
        List<Cliente> clientes = controlador.getClientes();
        for (int i = 0; i < clientes.size(); i++) {
            comboCliente.getItems().add((i + 1) + " - " + clientes.get(i).getNombre());
        }

        ComboBox<String> comboVuelo = new ComboBox<>();
        for (Vuelo v : controlador.getVuelos()) {
            comboVuelo.getItems().add(v.getId() + " - " + v.getDestino().getNombre()
                    + " - " + v.getFechaSalida());
        }

        ComboBox<String> comboTipo = new ComboBox<>();
        comboTipo.getItems().addAll("Pasaje", "Encomienda");
        comboTipo.setValue("Pasaje");

        ComboBox<Double> comboCantidad = new ComboBox<>();
        CheckBox checkEmergencia = new CheckBox("Eximir pago por estado de emergencia");

        comboVuelo.setOnAction(event -> {
            cargarCantidades(comboVuelo, comboTipo, comboCantidad);
        });
        comboTipo.setOnAction(event -> {
            cargarCantidades(comboVuelo, comboTipo, comboCantidad);
        });

        Button botonCrear = new Button("Crear reserva");
        botonCrear.setOnAction(event -> {
            Cliente cliente = null;
            for (int i = 0; i < clientes.size(); i++) {
                String nombre = (i + 1) + " - " + clientes.get(i).getNombre();
                if (nombre.equals(comboCliente.getValue())) {
                    cliente = clientes.get(i);
                }
            }
            Vuelo vuelo = buscarVuelo(comboVuelo.getValue());
            Double cantidad = comboCantidad.getValue();

            if (cliente == null || vuelo == null || cantidad == null) {
                mensajeEstado.setText("Seleccione cliente, vuelo y cantidad.");
                return;
            }

            Reserva reserva;

            if ("Pasaje".equals(comboTipo.getValue())) {
            double personas = cantidad;

            reserva = controlador.crearReserva(cliente, vuelo, (int) personas, checkEmergencia.isSelected());
            } else {
            reserva = controlador.crearReservaEncomienda(cliente, vuelo, cantidad);
            }

            if (reserva == null) {
                mensajeEstado.setText("No hay disponibilidad en ese vuelo.");
            } else {
                mensajeEstado.setText("Reserva creada. Precio: $" + controlador.cotizar(reserva));
                cargarReservas();
                cargarCantidades(comboVuelo, comboTipo, comboCantidad);
            }
        });

        HBox filaCliente = new HBox(10, new Label("Cliente"), comboCliente);
        HBox filaVuelo = new HBox(10, new Label("Vuelo"), comboVuelo);
        HBox filaTipo = new HBox(10, new Label("Tipo"), comboTipo);
        HBox filaCantidad = new HBox(10, new Label("Personas / kg"), comboCantidad);

        tablaReservas = new TableView<>();
        tablaReservas.setPrefHeight(130);

        TableColumn<Reserva, String> columnaVuelo = new TableColumn<>("Vuelo");
        columnaVuelo.setCellValueFactory(new PropertyValueFactory<>("vueloMostrar"));
        TableColumn<Reserva, String> columnaCliente = new TableColumn<>("Cliente");
        columnaCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        TableColumn<Reserva, String> columnaTipo = new TableColumn<>("Tipo");
        columnaTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        TableColumn<Reserva, String> columnaCantidad = new TableColumn<>("Personas / kg");
        columnaCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidadMostrar"));
        TableColumn<Reserva, String> columnaEstado = new TableColumn<>("Estado");
        columnaEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        TableColumn<Reserva, Double> columnaPrecio = new TableColumn<>("Precio ($)");
        columnaPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        TableColumn<Reserva, LocalDateTime> columnaFecha = new TableColumn<>("Fecha");
        columnaFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));

        tablaReservas.getColumns().add(columnaVuelo);
        tablaReservas.getColumns().add(columnaCliente);
        tablaReservas.getColumns().add(columnaTipo);
        tablaReservas.getColumns().add(columnaCantidad);
        tablaReservas.getColumns().add(columnaEstado);
        tablaReservas.getColumns().add(columnaPrecio);
        tablaReservas.getColumns().add(columnaFecha);
        cargarReservas();

        ComboBox<String> comboPago = new ComboBox<>();
        comboPago.getItems().addAll("Efectivo", "Tarjeta", "Transferencia");
        Button botonPagar = new Button("Registrar pago");
        botonPagar.setOnAction(event -> {
            Reserva seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
            if (seleccionada == null || comboPago.getValue() == null) {
                mensajeEstado.setText("Seleccione una reserva y un medio de pago.");
                return;
            }
            if ("Pagada".equals(seleccionada.getEstado())) {
                mensajeEstado.setText("Esa reserva ya está pagada.");
                return;
            }
            controlador.registrarPago(seleccionada, comboPago.getValue());
            mensajeEstado.setText("Pago registrado.");
            cargarReservas();
        });

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        HBox filaPago = new HBox(10, comboPago, botonPagar);
        root = new VBox(5);
        root.getChildren().addAll(mensajePrincipal, filaCliente, filaVuelo, filaTipo,
                filaCantidad, checkEmergencia, botonCrear, mensajeEstado, tablaReservas, filaPago, botonRetroceder);
    }

    private Vuelo buscarVuelo(String seleccionado) {
        for (Vuelo v : controlador.getVuelos()) {
            String texto = v.getId() + " - " + v.getDestino().getNombre()
                    + " - " + v.getFechaSalida();
            if (texto.equals(seleccionado)) {
                return v;
            }
        }
        return null;
    }

    // Carga números según el tipo de reserva y el avión seleccionado.
    private void cargarCantidades(ComboBox<String> comboVuelo, ComboBox<String> comboTipo,
            ComboBox<Double> comboCantidad) {
        Vuelo vuelo = buscarVuelo(comboVuelo.getValue());
        List<Double> cantidades = new ArrayList<>();
        if (vuelo != null) {
            if ("Pasaje".equals(comboTipo.getValue())) {
                for (double i = 1; i <= vuelo.getAvion().getCantidadAsientos(); i++) {
                    if (vuelo.hayDisponibilidad((int) i)) {
                        cantidades.add(i);
                    }
                }
            } else {
                for (double peso = 0.5; peso <= vuelo.calcularCapacidadRestante(); peso += 0.5) {
                    cantidades.add(peso);
                }
            }
        }
        comboCantidad.getItems().setAll(cantidades);
        comboCantidad.setValue(null);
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