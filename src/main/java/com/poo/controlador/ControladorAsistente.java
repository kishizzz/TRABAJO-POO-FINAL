package com.poo.controlador;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.modelo.Cliente;
import com.poo.modelo.Destino;
import com.poo.modelo.Encomienda;
import com.poo.modelo.Venta;
import com.poo.modelo.Vuelo;
import com.poo.modelo.Reserva;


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

    public double cotizar(Reserva reserva){
    return reserva.calcularPrecio();
    }
    public List<Cliente> getClientes() {
        return clientes;
    }

    public Reserva crearReserva(Cliente cliente, Vuelo vuelo, int cantidadPersonas){
    if (vuelo.hayDisponibilidad(cantidadPersonas)) {
        Reserva reserva = new Reserva(LocalDateTime.now(), "Pasaje", cantidadPersonas, vuelo, cliente);
        vuelo.agregarReserva(reserva);
        return reserva; 

    }
    return null;
    }

    public Reserva crearReservaEncomienda(Cliente cliente, Vuelo vuelo, double pesoKg){
    if (vuelo.agregarPeso(pesoKg)) {
        Encomienda encomienda = new Encomienda(pesoKg, LocalDateTime.now());
        Reserva reserva = new Reserva(LocalDateTime.now(), "Encomienda", 0, vuelo, cliente);
        reserva.setEncomienda(encomienda);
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

}

