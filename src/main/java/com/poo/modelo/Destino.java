package com.poo.modelo; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

public class Destino {
    private String nombre; 
    private double precioPasaje; 
    private double precioPorKgEncomienda;

    public Destino(String nombre, double precioPasaje, double precioPorKgEncomienda ){
        this.nombre = nombre; 
        this.precioPasaje = precioPasaje; 
        this.precioPorKgEncomienda = precioPorKgEncomienda; 
    }

    public String getNombre(){
        return this.nombre; 
    }

    public double getPrecioPasaje(){
        return this.precioPasaje; 
    }

    public double getPrecioPorKgEncomienda(){
    return this.precioPorKgEncomienda; 
    }
    
}
