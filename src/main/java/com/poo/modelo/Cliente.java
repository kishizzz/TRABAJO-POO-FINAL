package com.poo.modelo; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

public class Cliente {
    private String nombre; 
    private boolean esPersonalEmergencia; 
    
    public Cliente(String nombre, boolean esPersonalEmergencia){
        this.nombre = nombre; 
        this.esPersonalEmergencia = esPersonalEmergencia; 


    }

    public String getNombre(){
        return this.nombre; 
    }

    public boolean getEsPersonalEmergencia(){
        return this.esPersonalEmergencia; 
    }

    public void setEsPersonalEmergencia(boolean esPersonalEmergencia){
    this.esPersonalEmergencia = esPersonalEmergencia;
}
}
