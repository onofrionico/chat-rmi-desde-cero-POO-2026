package ar.edu.unlu.chatmvc.vista;

import ar.edu.unlu.chatmvc.controlador.IControlador;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Ventana de inicio de sesion del chat RMI.
 *
 * Identica en estructura a la del ejemplo MVC local. La diferencia esta
 * en el Controlador que recibe las acciones: en este caso, el Controlador
 * se comunica con un servidor RMI remoto.
 *
 * La Vista no sabe nada de RMI: solo conoce al IControlador.
 * Esto es el principio de desacoplamiento del patron MVC.
 */
public class VentanaLogin extends Stage {

    private IControlador controlador;
    private TextField campoNombre;
    private Label etiquetaError;

    /**
     * @param controlador El controlador cliente que procesara la conexion via RMI.
     */
    public VentanaLogin(IControlador controlador) {
        this.controlador = controlador;
        construirInterfaz();
    }

    private void construirInterfaz() {
        setTitle("Chat RMI-MVC - Iniciar Sesion");
        setResizable(false);

        VBox contenedor = new VBox(12);
        contenedor.setPadding(new Insets(30));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setStyle("-fx-background-color: #f5f5f5;");

        Label titulo = new Label("Bienvenido al Chat RMI-MVC");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label subtitulo = new Label("Patron: RMI + Modelo - Vista - Controlador");
        subtitulo.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        Label separador = new Label("");

        Label etiquetaNombre = new Label("Nombre de usuario:");
        etiquetaNombre.setStyle("-fx-font-size: 14px;");

        campoNombre = new TextField();
        campoNombre.setPromptText("Ingrese su nombre...");
        campoNombre.setMaxWidth(250);

        Button botonConectar = new Button("Conectar al servidor");
        botonConectar.setDefaultButton(true);
        botonConectar.setMinWidth(160);
        botonConectar.setStyle(
            "-fx-background-color: #8e44ad; -fx-text-fill: white; " +
            "-fx-font-size: 14px; -fx-padding: 8 20;"
        );
        botonConectar.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                manejarConexion();
            }
        });

        etiquetaError = new Label();
        etiquetaError.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 12px;");
        etiquetaError.setWrapText(true);
        etiquetaError.setMaxWidth(300);

        contenedor.getChildren().addAll(
            titulo, subtitulo, separador,
            etiquetaNombre, campoNombre,
            botonConectar, etiquetaError
        );

        Scene escena = new Scene(contenedor, 400, 300);
        setScene(escena);
    }

    private void manejarConexion() {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrarError("Por favor ingrese un nombre de usuario.");
            return;
        }
        etiquetaError.setText("Conectando...");
        controlador.conectarUsuario(nombre);
    }

    public void mostrarError(String mensaje) {
        etiquetaError.setText(mensaje);
    }

    public void limpiar() {
        campoNombre.clear();
        etiquetaError.setText("");
    }
}
