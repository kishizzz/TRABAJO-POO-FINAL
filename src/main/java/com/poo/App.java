package com.poo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.controlador.ControladorAsistente;
import com.poo.controlador.ControladorGerente;
import com.poo.modelo.Asistente;
import com.poo.modelo.Avion;
import com.poo.modelo.Cliente;
import com.poo.modelo.Destino;
import com.poo.modelo.Gerente;
import com.poo.modelo.Venta;
import com.poo.modelo.Vuelo;
import com.poo.vista.PantallaInicio;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    // Datos compartidos de la aplicación (accesibles desde las vistas con App.getXxx())
    private static List<Destino> destinos;
    private static List<Avion> aviones;
    private static List<Vuelo> vuelos;
    private static List<Venta> ventas;
    private static List<Cliente> clientes;

    private static Gerente gerente;
    private static Asistente asistente;

    private static ControladorGerente controladorGerente;
    private static ControladorAsistente controladorAsistente;

    @Override
    public void start(Stage stage) {
        cargarDatos();

        PantallaInicio inicio = new PantallaInicio(stage, controladorAsistente); // Llama a la pantalla
        Scene scene = new Scene(inicio.getRoot(), 500, 400);

        stage.setTitle("AeroChinquihue");
        stage.setScene(scene);
        stage.show();
    }

    /** Carga los destinos, aviones, vuelos y crea los controladores (antes estaba en Main.java). */
    private void cargarDatos() {
        destinos = new ArrayList<>();
        destinos.add(new Destino("Cochamó", 20000, 5000));
        destinos.add(new Destino("Puelo bajo", 20000, 5000));
        destinos.add(new Destino("Contao", 20000, 5000));
        destinos.add(new Destino("Rio Negro", 25000, 6000));
        destinos.add(new Destino("Pupelde", 25000, 6000));
        destinos.add(new Destino("Chepu", 30000, 8000));
        destinos.add(new Destino("Ayacara", 30000, 8000));
        destinos.add(new Destino("Pillan", 40000, 12000));
        destinos.add(new Destino("Reñihue", 40000, 12000));
        destinos.add(new Destino("Isla Quenac", 40000, 12000));
        destinos.add(new Destino("Palqui", 40000, 12000));
        destinos.add(new Destino("Chaiten", 50000, 15000));
        destinos.add(new Destino("Santa Barbara", 50000, 15000));

        aviones = new ArrayList<>();
        aviones.add(new Avion("CESSNA 310", 5, 910));
        aviones.add(new Avion("CESSNA 208 CARAVAN ", 9, 1315));
        aviones.add(new Avion("LET 410 UVP-E20", 19, 1800));

        vuelos = new ArrayList<>();
        vuelos.add(new Vuelo(1, destinos.get(0), aviones.get(1), "Programado",
                LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), false));
        vuelos.add(new Vuelo(2, destinos.get(1), aviones.get(2), "Programado",
                LocalDateTime.of(2026, 12, 4, 9, 0), LocalDateTime.of(2026, 12, 4, 11, 0), false));
        vuelos.add(new Vuelo(3, destinos.get(2), aviones.get(0), "Programado",
                LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), false));
        vuelos.add(new Vuelo(4, destinos.get(0), aviones.get(2), "Programado",
                LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), true));

        ventas = new ArrayList<>();

        gerente = new Gerente("Nombre del gerente");
        asistente = new Asistente("Nombre del asistente");

        controladorGerente = new ControladorGerente(vuelos, ventas);
        controladorAsistente = new ControladorAsistente(vuelos, ventas, clientes);

        // Salida por consola de verificación (opcional, se puede borrar)
        System.out.println("Vuelos cargados: " + vuelos.size());
        for (Vuelo v : vuelos) {
            System.out.println(v.getId() + " - " + v.getDestino().getNombre()
                    + " - " + v.getAvion().getTipoAvion()
                    + " - " + v.getFechaSalida()
                    + " - " + v.getEstado());
        }
        System.out.println("Ventas registradas: " + ventas.size());
        System.out.println("Vuelos del gerente: " + controladorGerente.verVuelosYDisponibilidad().size());
    }

    // ===== Getters para que las pantallas puedan usar los datos y controladores =====

    public static List<Destino> getDestinos() {
        return destinos;
    }

    public static List<Avion> getAviones() {
        return aviones;
    }

    public static List<Vuelo> getVuelos() {
        return vuelos;
    }

    public static List<Venta> getVentas() {
        return ventas;
    }

    public static Gerente getGerente() {
        return gerente;
    }

    public static Asistente getAsistente() {
        return asistente;
    }

    public static ControladorGerente getControladorGerente() {
        return controladorGerente;
    }

    public static ControladorAsistente getControladorAsistente() {
        return controladorAsistente;
    }

    public static void main(String[] args) {
        launch(args);
    }
}