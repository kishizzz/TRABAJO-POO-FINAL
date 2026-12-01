package com.poo.controlador;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.modelo.Destino;
import com.poo.modelo.Venta;
import com.poo.modelo.Vuelo;
import com.poo.modelo.Reserva;

public class ControladorAsistente {
    private List<Vuelo> vuelos;
    private List<Venta> ventas;

    public ControladorAsistente(List<Vuelo> vuelos, List<Venta> ventas){
        this.vuelos = vuelos;
        this.ventas = ventas;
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
}
