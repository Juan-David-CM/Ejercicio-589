/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopagina589;

import java.time.LocalDate;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author tomas
 */
public class VentanaContacto extends Application {

    // Etiquetas
    Label nombres = new Label("Nombres:");
    Label apellidos = new Label("Apellidos:");
    Label fechaNacimiento = new Label("Fecha nacimiento:");
    Label direccion = new Label("Dirección:");
    Label correo = new Label("Correo:");
    Label telefono = new Label("Teléfono:");

    // Campos de texto
    TextField campoNombres = new TextField();
    TextField campoApellidos = new TextField();
    DatePicker campoFechaNacimiento = new DatePicker();
    TextField campoDireccion = new TextField();
    TextField campoCorreo = new TextField();
    TextField campoTelefono = new TextField();

    // ListView
    ListView<String> lista = new ListView<>();

    // Botón
    Button agregar = new Button("Agregar");

    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override
    public void start(Stage stage) {

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);

        // Añadir labels
        grid.add(nombres, 0, 0);
        grid.add(apellidos, 0, 1);
        grid.add(fechaNacimiento, 0, 2);
        grid.add(direccion, 0, 3);
        grid.add(telefono, 0, 4);
        grid.add(correo, 0, 5);

        // Añadir campos
        grid.add(campoNombres, 1, 0);
        grid.add(campoApellidos, 1, 1);
        grid.add(campoFechaNacimiento, 1, 2);
        grid.add(campoDireccion, 1, 3);
        grid.add(campoTelefono, 1, 4);
        grid.add(campoCorreo, 1, 5);

        // ListView
        grid.add(lista, 2, 0, 1, 7);

        // Botón
        VBox buttonBox = new VBox(agregar);
        agregar.setMaxWidth(Double.MAX_VALUE);
        grid.add(buttonBox, 0, 6, 1, 2);

        // Acción botón
        agregar.setOnAction(e -> mostrarDatos());

        grid.setStyle(
            "-fx-padding: 10;" +
            "-fx-border-style: solid inside;" +
            "-fx-border-width: 2;" +
            "-fx-border-insets: 5;" +
            "-fx-border-radius: 5;" +
            "-fx-border-color: green;"
        );

        Scene scene = new Scene(grid, 600, 300);
        stage.setScene(scene);
        stage.setTitle("Detalles del contacto");
        stage.show();
    }

    private void mostrarDatos() {
        String a = campoNombres.getText();
        String b = campoApellidos.getText();
        LocalDate c = campoFechaNacimiento.getValue();
        String d = campoDireccion.getText();
        String e = campoTelefono.getText();
        String f = campoCorreo.getText();

        if (a.equals("") || b.equals("") || d.equals("") || e.equals("") || f.equals("")) {
            Alert mensaje = new Alert(Alert.AlertType.INFORMATION);
            mensaje.setTitle("Mensaje");
            mensaje.setHeaderText("Error en ingreso de datos");
            mensaje.setContentText("No se permiten campos vacíos");
            mensaje.showAndWait();
        } else {
            Contacto contacto = new Contacto(a, b, c, d, e, f);
            ListaContactos listaContactos = new ListaContactos();
            listaContactos.agregarContacto(contacto);

            String data = a + "-" + b + "-" + c + "-" + d + "-" + e + "-" + f;
            lista.getItems().add(data);

            // Limpiar campos
            campoNombres.setText("");
            campoApellidos.setText("");
            campoFechaNacimiento.setValue(null);
            campoDireccion.setText("");
            campoTelefono.setText("");
            campoCorreo.setText("");
        }
    }
}
