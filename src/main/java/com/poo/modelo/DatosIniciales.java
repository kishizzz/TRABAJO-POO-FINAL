package com.poo.modelo; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatosIniciales {

    public static List<Destino> crearDestinos(){
    List<Destino> destinos = new ArrayList<>();

    destinos.add(new Destino("Cochamo", 20000, 5000));
    destinos.add(new Destino("Puelo Bajo", 20000, 5000));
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

    return destinos;
    }

    public static List<Avion> crearAviones(){
    List<Avion> aviones = new ArrayList<>();

    aviones.add(new Avion("CESSNA 310", 5, 910));
    aviones.add(new Avion("CESSNA 208 CARAVAN", 9, 1315));
    aviones.add(new Avion("LET 410 UVP-E20", 19, 1800));

    return aviones;
    }
    public static List<Vuelo> crearVuelos(List<Destino> destinos, List<Avion> aviones){
    List<Vuelo> vuelos = new ArrayList<>();

    vuelos.add(new Vuelo(1, destinos.get(0), aviones.get(1), "Programado", LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), false));
    vuelos.add(new Vuelo(2, destinos.get(1), aviones.get(2), "Programado", LocalDateTime.of(2026, 12, 4, 9, 0), LocalDateTime.of(2026, 12, 4, 11, 0), false));
    vuelos.add(new Vuelo(3, destinos.get(2), aviones.get(0), "Programado", LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), false));
    vuelos.add(new Vuelo(4, destinos.get(0), aviones.get(2), "Programado", LocalDateTime.of(2026, 12, 1, 9, 0), LocalDateTime.of(2026, 12, 1, 10, 0), true));

    return vuelos;
    }


}
