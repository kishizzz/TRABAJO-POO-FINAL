
package com.poo.vista;

import java.util.ArrayList;
import java.util.List;

import com.poo.modelo.Cliente;
import com.poo.modelo.Vuelo;

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaGestionClientes {
    private VBox root;
    private Stage stage;
    private List<Cliente> clientes;

    public PantallaGestionClientes(Stage stage){
        this.stage = stage;
        clientes = new ArrayList<>();

        Label mensajePrincipal = new Label("Gestión de Clientes.");

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        Label nombreLabel = new Label("Nombre");
        TextField ingresaNombre = new TextField();
        CheckBox checkEmergencia = new CheckBox("Emergencia"); // Una casilla para confirmar, basicamente para boolean

        Button botonAgregar = new Button("Agregar cliente");
        botonAgregar.setOnAction(event -> {

            String nombre = ingresaNombre.getText();// Guarda el nombre
            System.out.println(nombre);

            boolean esEmergente = checkEmergencia.isSelected(); // Guarda el boolean de emergencia
            System.out.println(esEmergente);

            Cliente nuevoCliente = new Cliente(nombre, esEmergente); // Guarda en una sola variable los datos del cliente
            clientes.add(nuevoCliente); // Se añade a la lista el nuevo cliente
            System.out.println(clientes.size());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, nombreLabel, ingresaNombre, checkEmergencia, botonAgregar, botonRetroceder);
    }

    public VBox getRoot(){
        return root;
    }
}