package ar.edu.unlu.chatmvc.vista;

import ar.edu.unlu.chatmvc.controlador.IControlador;
import ar.edu.unlu.chatmvc.modelo.Evento;
import ar.edu.unlu.chatmvc.modelo.Mensaje;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.List;

/**
 * Ventana principal del chat con soporte para RMI.
 *
 * DIFERENCIA CLAVE con el ejemplo MVC local:
 *
 * En el ejemplo MVC local, cuando el Modelo notificaba a la vista, la llamada
 * venia del mismo hilo de JavaFX (porque el usuario hizo click en un boton).
 * No habia problema de hilos.
 *
 * En este ejemplo RMI, el servidor llama al metodo recibirActualizacion() desde
 * un hilo RMI diferente al hilo de JavaFX. Si intentaramos actualizar la
 * interfaz grafica directamente desde ese hilo RMI, JavaFX lanzaria una
 * excepcion (IllegalStateException: Not on FX application thread).
 *
 * SOLUCION: Platform.runLater()
 * Este metodo de JavaFX recibe un Runnable y lo programa para ejecutarse
 * en el hilo de JavaFX lo antes posible. Esto garantiza que las
 * actualizaciones de la UI sean seguras.
 *
 * Se usa una clase anonima (implementacion de Runnable) para evitar lambdas
 * y mantener el codigo en paradigma OOP puro.
 */
public class VentanaChat extends Stage {

    private IControlador controlador;
    private String nombreUsuario;

    private TextArea areaMensajes;
    private ListView<String> listaUsuarios;
    private TextField campoMensaje;

    /**
     * @param controlador   El controlador cliente de esta sesion.
     * @param nombreUsuario Nombre del usuario conectado.
     */
    public VentanaChat(IControlador controlador, String nombreUsuario) {
        this.controlador = controlador;
        this.nombreUsuario = nombreUsuario;
        construirInterfaz();
    }

    // -------------------------------------------------------------------------
    // Construccion de la interfaz (igual al ejemplo MVC local)
    // -------------------------------------------------------------------------

    private void construirInterfaz() {
        setTitle("Chat RMI-MVC - " + nombreUsuario);
        setMinWidth(640);
        setMinHeight(420);

        BorderPane raiz = new BorderPane();
        raiz.setPadding(new Insets(10));
        raiz.setStyle("-fx-background-color: #ecf0f1;");

        raiz.setTop(construirPanelSuperior());
        BorderPane.setMargin(raiz.getTop(), new Insets(0, 0, 8, 0));

        raiz.setCenter(construirPanelCentral());

        raiz.setBottom(construirPanelInferior());
        BorderPane.setMargin(raiz.getBottom(), new Insets(8, 0, 0, 0));

        setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                event.consume();
                controlador.desconectarUsuario();
            }
        });

        Scene escena = new Scene(raiz, 720, 500);
        setScene(escena);
    }

    private HBox construirPanelSuperior() {
        HBox panel = new HBox(10);
        panel.setStyle("-fx-background-color: #6c3483; -fx-padding: 10;");

        Label titulo = new Label("Chat RMI-MVC");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label etiquetaUsuario = new Label("Conectado como: " + nombreUsuario);
        etiquetaUsuario.setStyle("-fx-font-size: 13px; -fx-text-fill: #d7bde2;");

        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);

        Button botonDesconectar = new Button("Desconectar");
        botonDesconectar.setStyle(
            "-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 13px;"
        );
        botonDesconectar.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                controlador.desconectarUsuario();
            }
        });

        panel.getChildren().addAll(titulo, etiquetaUsuario, espacio, botonDesconectar);
        return panel;
    }

    private HBox construirPanelCentral() {
        HBox panel = new HBox(10);

        VBox columnaIzquierda = new VBox(5);
        HBox.setHgrow(columnaIzquierda, Priority.ALWAYS);

        Label etiquetaMensajes = new Label("Mensajes:");
        etiquetaMensajes.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");

        areaMensajes = new TextArea();
        areaMensajes.setEditable(false);
        areaMensajes.setWrapText(true);
        areaMensajes.setStyle("-fx-font-family: monospace; -fx-font-size: 13px;");
        VBox.setVgrow(areaMensajes, Priority.ALWAYS);

        columnaIzquierda.getChildren().addAll(etiquetaMensajes, areaMensajes);

        VBox columnaDerecha = new VBox(5);
        columnaDerecha.setMinWidth(160);
        columnaDerecha.setMaxWidth(200);

        Label etiquetaUsuarios = new Label("Usuarios conectados:");
        etiquetaUsuarios.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");

        listaUsuarios = new ListView<>();
        VBox.setVgrow(listaUsuarios, Priority.ALWAYS);

        columnaDerecha.getChildren().addAll(etiquetaUsuarios, listaUsuarios);

        panel.getChildren().addAll(columnaIzquierda, columnaDerecha);
        return panel;
    }

    private HBox construirPanelInferior() {
        HBox panel = new HBox(8);

        campoMensaje = new TextField();
        campoMensaje.setPromptText("Escribi tu mensaje aqui...");
        campoMensaje.setStyle("-fx-font-size: 14px;");
        HBox.setHgrow(campoMensaje, Priority.ALWAYS);

        Button botonEnviar = new Button("Enviar");
        botonEnviar.setDefaultButton(true);
        botonEnviar.setMinWidth(80);
        botonEnviar.setStyle(
            "-fx-background-color: #8e44ad; -fx-text-fill: white; -fx-font-size: 14px;"
        );
        botonEnviar.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                enviarMensaje();
            }
        });

        panel.getChildren().addAll(campoMensaje, botonEnviar);
        return panel;
    }

    private void enviarMensaje() {
        String contenido = campoMensaje.getText().trim();
        if (!contenido.isEmpty()) {
            controlador.enviarMensaje(contenido);
            campoMensaje.clear();
            campoMensaje.requestFocus();
        }
    }

    // -------------------------------------------------------------------------
    // Recepcion de callbacks del servidor (llamados desde hilo RMI)
    // -------------------------------------------------------------------------

    /**
     * El AdaptadorVistaRemota llama a este metodo cuando el servidor
     * notifica un cambio. Como viene de un hilo RMI, usamos Platform.runLater()
     * para actualizar la UI de forma segura en el hilo de JavaFX.
     *
     * @param evento El tipo de cambio ocurrido en el servidor.
     */
    public void recibirActualizacion(Evento evento) {
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                refrescarMensajes();
                refrescarUsuarios();
            }
        });
    }

    private void refrescarMensajes() {
        List<Mensaje> mensajes = controlador.getMensajes();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < mensajes.size(); i++) {
            sb.append(mensajes.get(i).toString());
            if (i < mensajes.size() - 1) {
                sb.append("\n");
            }
        }
        areaMensajes.setText(sb.toString());
        areaMensajes.setScrollTop(Double.MAX_VALUE);
    }

    private void refrescarUsuarios() {
        List<String> usuarios = controlador.getUsuariosConectados();
        listaUsuarios.getItems().clear();
        for (int i = 0; i < usuarios.size(); i++) {
            listaUsuarios.getItems().add(usuarios.get(i));
        }
    }
}
