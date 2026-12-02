package com.poo.controlador; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.poo.modelo.Avion;
import com.poo.modelo.Destino;
import com.poo.modelo.Venta;
import com.poo.modelo.Vuelo;


public class ControladorGerente {
    private List<Vuelo> vuelos;
    private List<Venta> ventas;

    public ControladorGerente(List<Vuelo> vuelos, List<Venta> ventas){
        this.vuelos = vuelos; 
        this.ventas = ventas; 
    }

    public List<Vuelo> verVuelosYDisponibilidad(){
        return this.vuelos; 
    }

    public List<Venta> verResumenVentas(LocalDateTime fecha){
    List<Venta> resultado = new ArrayList<>();
    for (Venta v : this.ventas) {
        if (v.getFecha().toLocalDate().equals(fecha.toLocalDate())) {
            resultado.add(v);
            }
        }
    return resultado;
    }

    public Vuelo crearVueloExtraordinario(Destino destino, Avion avion, LocalDateTime fechaSalida, LocalDateTime fechaLlegada){
        Vuelo vuelo = new Vuelo(this.vuelos.size() + 1, destino, avion, "Programado", fechaSalida, fechaLlegada, true);
        this.vuelos.add(vuelo);
        return vuelo;
        

    }

    public void modificarEstadoVuelo(int id, String nuevoEstado){
    for (Vuelo v : this.vuelos) {
        if (v.getId() == id) {
            v.setEstado(nuevoEstado);
        }
    }
}
}
