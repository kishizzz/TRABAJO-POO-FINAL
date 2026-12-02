package com.poo.vista; // Hecho por Krishna Gallardo, Alonso González, Samuel Dorta y Alex Almonacid

import com.poo.controlador.ControladorAsistente;
import com.poo.modelo.Cliente;
import com.poo.modelo.Persistencia;

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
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

        Label nombreLabel = new Label("Nombre"); // Ingresa texto
        TextField ingresaNombre = new TextField(); // Campo para texto
        CheckBox checkEmergencia = new CheckBox("Emergencia"); // Una casilla para confirmar, basicamente para boolean

        TableView<Cliente> tablaClientes = new TableView<>(); // Crea tabla

        TableColumn<Cliente, String> columnaNombres = new TableColumn<>("Nombre");
        columnaNombres.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        tablaClientes.getColumns().add(columnaNombres);

        TableColumn<Cliente, Boolean> columnaEmergencia = new TableColumn<>("Emergencia");
        columnaEmergencia.setCellValueFactory(new PropertyValueFactory<>("esPersonalEmergencia"));
        tablaClientes.getColumns().add(columnaEmergencia);

        Button botonAgregar = new Button("Agregar cliente");
        botonAgregar.setOnAction(event -> {

            String nombre = ingresaNombre.getText();// Guarda el nombre
            System.out.println(nombre);

            boolean esEmergente = checkEmergencia.isSelected(); // Guarda el boolean de emergencia
            System.out.println(esEmergente);

            Cliente nuevoCliente = new Cliente(nombre, esEmergente); // Guarda en una sola variable los datos del cliente
            controlador.getClientes().add(nuevoCliente); // Se añade a la lista del controlador, que no se borra al cambiar de pantalla
            System.out.println(controlador.getClientes().size());

            Persistencia.guardarClientes(controlador.getClientes()); // <-- NUEVA (movida aquí)

            tablaClientes.getItems().setAll(controlador.getClientes());
        });

        tablaClientes.getItems().setAll(controlador.getClientes());
        Button botonEliminar = new Button("Eliminar cliente seleccionado");
        botonEliminar.setOnAction(event -> {
            Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                controlador.eliminarCliente(seleccionado.getNombre());
                Persistencia.guardarClientes(controlador.getClientes()); // <-- NUEVA
                tablaClientes.getItems().setAll(controlador.getClientes());
            }
            
        });

        Button botonModificar = new Button("Aplicar emergencia al seleccionado");
        botonModificar.setOnAction(event -> {
            Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                controlador.modificarCliente(seleccionado.getNombre(), checkEmergencia.isSelected());
                Persistencia.guardarClientes(controlador.getClientes()); // <-- NUEVA
                tablaClientes.getItems().setAll(controlador.getClientes());
            }
        });

        Button botonRetroceder = new Button("Retroceder");
        botonRetroceder.setOnAction(event -> {
            PantallaAsistente retroceso = new PantallaAsistente(stage, controlador);
            stage.getScene().setRoot(retroceso.getRoot());
        });
        
        root = new VBox(10);
        root.getChildren().addAll(mensajePrincipal, nombreLabel, ingresaNombre,
            checkEmergencia, botonAgregar, tablaClientes, botonEliminar, botonModificar, botonRetroceder);
        // Es como un constructor, se incluye todas las variables incluyendo: botones, checks, texto. 
        // Todo lo que aparecera en pantalla
    }

    public VBox getRoot(){
        return root;
    }
}