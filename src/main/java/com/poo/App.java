package com.poo; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import java.io.File;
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
import com.poo.modelo.Persistencia;
import com.poo.modelo.Venta;
import com.poo.modelo.Vuelo;
import com.poo.vista.PantallaInicio;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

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
        PantallaInicio inicio = new PantallaInicio(stage, controladorAsistente);
        Scene scene = new Scene(inicio.getRoot(), 500, 400);
        stage.setTitle("AeroChinquihue");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        Persistencia.guardarVuelos(vuelos);
        Persistencia.guardarReservas(vuelos);
        Persistencia.guardarVentas(ventas);
        Persistencia.guardarClientes(clientes); 
    }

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
        File archivoVuelos = new File("vuelos.txt");
        if (archivoVuelos.exists()) {
            vuelos = Persistencia.cargarVuelos(destinos, aviones);
        }else {
        vuelos.add(new Vuelo(1, destinos.get(0), aviones.get(1), "Programado",
                LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), false));
        vuelos.add(new Vuelo(2, destinos.get(1), aviones.get(2), "Programado",
                LocalDateTime.of(2026, 12, 4, 9, 0), LocalDateTime.of(2026, 12, 4, 11, 0), false));
        vuelos.add(new Vuelo(3, destinos.get(2), aviones.get(0), "Programado",
                LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), false));
        vuelos.add(new Vuelo(4, destinos.get(0), aviones.get(2), "Programado",
                LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), true));
        }
        
        if (new File("ventas.txt").exists()) {
            ventas = Persistencia.cargarVentas();
        } else {
            ventas = new ArrayList<>();
        }

        clientes = new ArrayList<>();
        if (new File("clientes.txt").exists()) {                
            clientes.addAll(Persistencia.cargarClientes());     
        }                                                     

        gerente = new Gerente("Nombre del gerente");
        asistente = new Asistente("Nombre del asistente");

        controladorGerente = new ControladorGerente(vuelos, ventas);
        controladorAsistente = new ControladorAsistente(vuelos, ventas, clientes);
        if (new File("reservas.txt").exists()) {
            Persistencia.cargarReservas(vuelos, clientes);
        }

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