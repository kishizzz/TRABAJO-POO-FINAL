package com.poo.vista;

import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Cliente;

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PantallaGestionClientes {
    private VBox root;
    private Stage stage;
    private ControladorAsistente controlador;

    public PantallaGestionClientes(Stage stage, ControladorAsistente controlador){
        this.stage = stage;
        this.controlador = controlador;

        Label mensajePrincipal = new Label("Gestión de Clientes.");

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });

        Label nombreLabel = new Label("Nombre"); // Ingresa texto
        TextField ingresaNombre = new TextField(); // Campo para texto
        CheckBox checkEmergencia = new CheckBox("Emergencia"); // Una casilla para confirmar, basicamente para boolean

        Button botonAgregar = new Button("Agregar cliente");
        botonAgregar.setOnAction(event -> {

            String nombre = ingresaNombre.getText();// Guarda el nombre
            System.out.println(nombre);

            boolean esEmergente = checkEmergencia.isSelected(); // Guarda el boolean de emergencia
            System.out.println(esEmergente);

            Cliente nuevoCliente = new Cliente(nombre, esEmergente); // Guarda en una sola variable los datos del cliente
            controlador.getClientes().add(nuevoCliente); // Se añade a la lista del controlador, que no se borra al cambiar de pantalla
            System.out.println(controlador.getClientes().size());
        });

        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, nombreLabel, ingresaNombre, checkEmergencia, botonAgregar, botonRetroceder);
        // Es como un constructor, se incluye todas las variables incluyendo: botones, checks, texto. Todo lo que aparecera en pantalla
    }

    public VBox getRoot(){
        return root;
    }
}