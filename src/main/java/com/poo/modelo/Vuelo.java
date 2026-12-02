package com.poo.modelo; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Vuelo {
    private int id;
    private Destino destino; 
    private Avion avion; 
    private String estado; 
    private LocalDateTime fechaSalida; 
    private LocalDateTime fechaLlegada; 
    private double pesoAcumulado; 
    private boolean esExtraordinario; 
    private List<Reserva> reservas;

    public Vuelo(int id, Destino destino, Avion avion, String estado, LocalDateTime fechaSalida, LocalDateTime fechaLlegada, boolean esExtraordinario){
        this.id = id; 
        this.destino = destino; 
        this.avion = avion; 
        this.estado = estado; 
        this.fechaSalida = fechaSalida; 
        this.fechaLlegada = fechaLlegada; 
        this.pesoAcumulado = 0; 
        this.reservas = new ArrayList<>();
        this.esExtraordinario = esExtraordinario; 
    }

    public int getId(){
        return this.id; 
    }

    public Destino getDestino(){
        return this.destino; 
    }

    public Avion getAvion(){
        return this.avion; 
    }

    public String getEstado(){
        return this.estado; 
    }

    public LocalDateTime getFechaSalida(){
        return this.fechaSalida; 
    }

    public LocalDateTime getFechaLlegada(){
        return this.fechaLlegada; 
    }

    public double getPesoAcumulado(){
        return this.pesoAcumulado; 
    }

    public boolean getEsExtraordinario(){
        return this.esExtraordinario; 
    }

    public List<Reserva> getReservas(){
        return this.reservas; 
    }



    public boolean hayDisponibilidad(int cantidad){
        int ocupados = 0;
        for (Reserva r : this.reservas) {
             ocupados = ocupados + r.getCantidadPersonas(); 
        }
        int libres = this.avion.getCantidadAsientos() - ocupados;
        if (cantidad <= libres) {
        return true;
    }
        return false;
    }

    public boolean agregarPeso(double kg){
        if ( kg <= this.calcularCapacidadRestante()) {
            this.pesoAcumulado = this.pesoAcumulado + kg; 
            return true; 
        }
        return false;
    }
                                                    //los metodos aun estan en proceso pero se añaden para coincidir con el UML
    public double calcularCapacidadRestante(){
        return this.avion.getPesoMaximo() - this.pesoAcumulado; 
    }

    public void agregarReserva(Reserva reserva){
    this.reservas.add(reserva);
    }

    public void setEstado(String estado){
    this.estado = estado;
}

}
