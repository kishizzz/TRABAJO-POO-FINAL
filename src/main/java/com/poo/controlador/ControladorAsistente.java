package com.poo.controlador; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.modelo.Cliente;
import com.poo.modelo.Destino;
import com.poo.modelo.Encomienda;
import com.poo.modelo.Reserva;
import com.poo.modelo.Venta;
import com.poo.modelo.Vuelo;
import java.time.LocalDate;
import java.time.LocalTime;


public class ControladorAsistente {
    private List<Vuelo> vuelos;
    private List<Venta> ventas;
    private List<Cliente> clientes;

    public ControladorAsistente(List<Vuelo> vuelos, List<Venta> ventas, List<Cliente> clientes){
        this.vuelos = vuelos;
        this.ventas = ventas;
        this.clientes = clientes;
    }

    public List<Vuelo> consultarDisponibilidad(Destino destino, LocalDateTime fechaSalida){
        List<Vuelo> resultado = new ArrayList<>();

        for (Vuelo v : this.vuelos) {
            if (v.getDestino().getNombre().equals(destino.getNombre())) {
                resultado.add(v);
            }
        }

        return resultado;
    }
    
    public List<Vuelo> consultarPorFechaYHorario(LocalDate fecha, LocalTime desde, LocalTime hasta){
        List<Vuelo> resultado = new ArrayList<>();
        for (Vuelo v : this.vuelos) {
            LocalDateTime salida = v.getFechaSalida();
            if (salida.toLocalDate().equals(fecha)) {
                LocalTime hora = salida.toLocalTime();
                if (!hora.isBefore(desde) && !hora.isAfter(hasta)) {
                    resultado.add(v);
                }
            }
        }
        return resultado;
    }

    public double cotizar(Reserva reserva){
    return reserva.calcularPrecio();
    }
    public List<Cliente> getClientes() {
        return clientes;
    }

    public Reserva crearReserva(Cliente cliente, Vuelo vuelo,
        int cantidadPersonas, boolean exencionEmergencia){

    if (vuelo.hayDisponibilidad(cantidadPersonas)) {
        Reserva reserva = new Reserva(LocalDateTime.now(),
                "Pasaje", cantidadPersonas, vuelo, cliente);

        if (cliente.getEsPersonalEmergencia() && exencionEmergencia
                && cantidadPersonas == 1) {
            reserva.setDescuento(1.0);
        } else if (contarVuelosRealizados(cliente) > 10) {
            reserva.setDescuento(0.10);
        }

        vuelo.agregarReserva(reserva);
        return reserva;
    }

    return null;
}

    public Reserva crearReservaEncomienda(Cliente cliente, Vuelo vuelo, double pesoKg){
        if (vuelo.agregarPeso(pesoKg)) {
            Encomienda encomienda = new Encomienda(pesoKg, vuelo.getFechaLlegada());
            Reserva reserva = new Reserva(LocalDateTime.now(), "Encomienda", 0, vuelo, cliente);
            reserva.setEncomienda(encomienda);
            if (contarVuelosRealizados(cliente) > 10) {
                reserva.setDescuento(0.10);
            }
            vuelo.agregarReserva(reserva);
            return reserva;
        }
        return null;
    }

    public List<Vuelo> getVuelos() {
    return vuelos;
}

    public void registrarPago(Reserva reserva, String medioPago){
            Venta venta = new Venta(this.ventas.size() + 1, LocalDateTime.now(), medioPago, reserva.calcularPrecio());
            this.ventas.add(venta);
            reserva.setVenta(venta);
            reserva.setEstado("Pagada");
        }
    
    public void agregarCliente(Cliente cliente){
        this.clientes.add(cliente);
    }

    public void eliminarCliente(String nombre){
    for (int i = 0; i < this.clientes.size(); i++) {
        if (this.clientes.get(i).getNombre().equals(nombre)) {
            this.clientes.remove(i);
            return;
        }
    }
}

    public void modificarCliente(String nombre, boolean esPersonalEmergencia){
    for (Cliente c : this.clientes) {
        if (c.getNombre().equals(nombre)) {
            c.setEsPersonalEmergencia(esPersonalEmergencia);
        }
    }
}

    public void eliminarVuelo(int id){
    for (int i = 0; i < this.vuelos.size(); i++) {
        if (this.vuelos.get(i).getId() == id) {
            this.vuelos.remove(i);
            return;
        }
        }
    }

    public int contarVuelosRealizados(Cliente cliente){
    int total = 0;

    for (Vuelo v : this.vuelos) {
        if (v.getEstado().equals("Realizado")) {
            boolean viajo = false;

            for (Reserva r : v.getReservas()) {
                if (r.getCliente().getNombre().equals(cliente.getNombre())
                        && r.getTipo().equals("Pasaje")
                        && r.getEstado().equals("Pagada")) {
                    viajo = true;
                }
            }

            if (viajo) {
                total++;
            }
        }
    }

    return total;

    
}
    public int contarClientesQuePagaron(){
        List<String> nombres = new ArrayList<>();

        for (Vuelo v : this.vuelos) {
            for (Reserva r : v.getReservas()) {
                String nombre = r.getCliente().getNombre();
                if (r.getTipo().equals("Pasaje")
                        && r.getEstado().equals("Pagada")
                        && !nombres.contains(nombre)) {
                    nombres.add(nombre);
                }
            }
        }

        return nombres.size();
    }
}