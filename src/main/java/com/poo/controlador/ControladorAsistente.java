package com.poo.controlador;

import java.util.ArrayList;
import java.util.List;

import com.poo.modelo.Cliente;
import com.poo.modelo.Venta;
import com.poo.modelo.Vuelo;

public class ControladorAsistente {
    private List<Vuelo> vuelos; 
    private List<Venta> ventas; 
    private List<Cliente> clientes;


    public ControladorAsistente(List<Vuelo> vuelos, List<Venta> ventas ){
        this.vuelos = vuelos; 
        this.ventas = ventas; 
        clientes = new ArrayList<>();
    }

        public List<Cliente> getClientes() {
        return clientes;
    }
    
}
