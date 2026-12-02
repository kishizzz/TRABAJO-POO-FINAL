package com.poo.modelo; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Persistencia {
    public static void guardarClientes(List<Cliente> clientes){
        try (PrintWriter escritor = new PrintWriter(new FileWriter("clientes.txt"))) {
            for (Cliente c : clientes) {
                escritor.println(c.getNombre() + ";" + c.getEsPersonalEmergencia());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar clientes: " + e.getMessage());
        }
    }
    public static List<Cliente> cargarClientes(){
        List<Cliente> clientes = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader("clientes.txt"))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split(";");
                clientes.add(new Cliente(partes[0], Boolean.parseBoolean(partes[1])));
            }
        } catch (IOException e) {
            System.out.println("Error al cargar clientes: " + e.getMessage());
        }
        return clientes;
    }
    public static void guardarVuelos(List<Vuelo> vuelos){
        try (PrintWriter escritor = new PrintWriter(new FileWriter("vuelos.txt"))) {
            for (Vuelo v : vuelos) {
                escritor.println(v.getId() + ";"
                + v.getDestino().getNombre() + ";"
                + v.getAvion().getTipoAvion() + ";"
                + v.getEstado() + ";"
                + v.getFechaSalida() + ";"
                + v.getFechaLlegada() + ";"
                + v.getEsExtraordinario());
                }
                } catch (IOException e) {
                    System.out.println("Error al guardar vuelos: " + e.getMessage());
                }
            }

public static List<Vuelo> cargarVuelos(List<Destino> destinos, List<Avion> aviones){
    List<Vuelo> vuelos = new ArrayList<>();

    try (BufferedReader lector = new BufferedReader(new FileReader("vuelos.txt"))) {
        String linea;
        while ((linea = lector.readLine()) != null) {
            String[] partes = linea.split(";");

            int id = Integer.parseInt(partes[0]);
            String estado = partes[3];
            LocalDateTime salida = LocalDateTime.parse(partes[4]);
            LocalDateTime llegada = LocalDateTime.parse(partes[5]);
            boolean extraordinario = Boolean.parseBoolean(partes[6]);
            Destino destino = null;
                for (Destino d : destinos) {
                    if (d.getNombre().equals(partes[1])) {
                        destino = d;
                        }
                    }
                Avion avion = null;
                    for (Avion a : aviones) {
                        if (a.getTipoAvion().equals(partes[2])) {
                            avion = a;
                         }
                    }
                    if (destino != null && avion != null) {
                        vuelos.add(new Vuelo(id, destino, avion, estado, salida, llegada, extraordinario));
                    }
        }
    } catch (IOException e) {
        System.out.println("Error al cargar vuelos: " + e.getMessage());
    }

    return vuelos;
    }

    public static void guardarReservas(List<Vuelo> vuelos){
        try (PrintWriter escritor = new PrintWriter(new FileWriter("reservas.txt"))) {
            for (Vuelo v : vuelos) {
                for (Reserva r : v.getReservas()) {
                    String linea = r.getFecha() + ";"
                    + r.getEstado() + ";"
                    + r.getTipo() + ";"
                    + r.getCantidadPersonas() + ";"
                    + r.getDescuento() + ";"
                    + v.getId() + ";"
                    + r.getCliente().getNombre();

                    if (r.getEncomienda() != null) {
                        linea = linea + ";" + r.getEncomienda().getPesoKg()
                        + ";" + r.getEncomienda().getFechaEntrega();
                    } else {
                        linea = linea + ";;";
                    }
                    escritor.println(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar reservas: " + e.getMessage());
        }

    }

    public static void cargarReservas(List<Vuelo> vuelos, List<Cliente> clientes){
        try (BufferedReader lector = new BufferedReader(new FileReader("reservas.txt"))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split(";", -1);
                LocalDateTime fecha = LocalDateTime.parse(partes[0]);
                String estado = partes[1];
                String tipo = partes[2];
                int cantidadPersonas = Integer.parseInt(partes[3]);

                double descuento = 0;

                if (!partes[4].isEmpty()) {
                descuento = Double.parseDouble(partes[4]);
                }

                int idVuelo = Integer.parseInt(partes[5]);
                String nombreCliente = partes[6];
                Vuelo vuelo = null;
                for (Vuelo v : vuelos) {
                    if (v.getId() == idVuelo) {
                        vuelo = v;
                    }
                }
                Cliente cliente = null;
                for (Cliente c : clientes) {
                    if (c.getNombre().equals(nombreCliente)) {
                        cliente = c;
                    }
                }
                if (cliente == null) {
                    cliente = new Cliente(nombreCliente, false);
                    clientes.add(cliente);
                }
                if (vuelo != null) {
                    Reserva reserva = new Reserva(fecha, tipo, cantidadPersonas, vuelo, cliente);
                    reserva.setEstado(estado);
                    reserva.setDescuento(descuento);
                    if (!partes[7].isEmpty()) {
                        double pesoKg = Double.parseDouble(partes[7]);
                        LocalDateTime fechaEntrega = LocalDateTime.parse(partes[8]);
                        Encomienda encomienda = new Encomienda(pesoKg, fechaEntrega);
                        encomienda.calcularPrecio(vuelo.getDestino().getPrecioPorKgEncomienda());
                        reserva.setEncomienda(encomienda);
                        vuelo.agregarPeso(pesoKg);
                    }
                    vuelo.agregarReserva(reserva);
                }
                }
            } catch (IOException e) {
                System.out.println("Error al cargar reservas: " + e.getMessage());
            }

    }

    public static void guardarVentas(List<Venta> ventas){
        try (PrintWriter escritor = new PrintWriter(new FileWriter("ventas.txt"))) {
            for (Venta v : ventas) {
                escritor.println(v.getId() + ";"
                + v.getFecha() + ";"
                + v.getMedioPago() + ";"
                + v.getMonto());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar ventas: " + e.getMessage());
        }
    }
    
    public static List<Venta> cargarVentas(){
        List<Venta> ventas = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader("ventas.txt"))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                LocalDateTime fecha = LocalDateTime.parse(partes[1]);
                String medioPago = partes[2];
                double monto = Double.parseDouble(partes[3]);
                ventas.add(new Venta(id, fecha, medioPago, monto));
            }
        } catch (IOException e) {
            System.out.println("Error al cargar ventas: " + e.getMessage());
        }
        return ventas;
    }


}