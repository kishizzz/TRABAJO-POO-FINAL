package com.poo.controlador;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.modelo.Cliente;
import com.poo.modelo.Destino;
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

<<<<<<< HEAD
    public double cotizar(Reserva reserva){
    return reserva.calcularPrecio();
=======
    public List<Cliente> getClientes() {
        return clientes;
>>>>>>> 936213df0075a82ed22c726c9cb5ec6016b41060
    }
}
