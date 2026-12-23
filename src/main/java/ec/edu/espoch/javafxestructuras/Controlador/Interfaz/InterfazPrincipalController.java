package ec.edu.espoch.javafxestructuras.Controlador.Interfaz;

import ec.edu.espoch.javafxestructuras.Controlador.modelo.Cola;
import ec.edu.espoch.javafxestructuras.Controlador.modelo.ControladorOperacion;
import ec.edu.espoch.javafxestructuras.Controlador.modelo.Historial;
import ec.edu.espoch.javafxestructuras.Controlador.modelo.Pila;
import ec.edu.espoch.javafxestructuras.Modelo.Objeto.Operacion;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class InterfazPrincipalController implements Initializable {

    private final ControladorOperacion controlador = new ControladorOperacion();
    private final Cola cola = new Cola();
    private final Pila pila = new Pila();
    private final Historial historial = new Historial();

    @FXML
    private TextField txtNumero1;
    @FXML
    private TextField txtNumero2;
    @FXML
    private Label lblResultado;
    @FXML
    private Label lblMensaje;
    @FXML
    private ListView<String> listHistorial;
    @FXML
    private ListView<String> listCola;
    @FXML
    private ListView<String> listPila;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        limpiarCampos();
        mostrarMensaje("Listo para calcular.");
    }

    @FXML
    private void calcularSuma() {
        try {
            Operacion operacion = controlador.calcular(txtNumero1.getText(), txtNumero2.getText());

            // Guardar en historial, cola y pila
            historial.agregar(operacion);
            cola.encolar(operacion);
            pila.apilar(operacion);

            lblResultado.setText(String.format("%.2f", operacion.getResultado()));
            mostrarMensaje("Suma realizada y guardada en historial, cola y pila.");
            actualizarListas();
        } catch (IllegalArgumentException e) {
            lblResultado.setText("Error");
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void limpiarCampos() {
        txtNumero1.clear();
        txtNumero2.clear();
        lblResultado.setText("0.00");

        // El botón limpiar borra también el historial, la cola y la pila
        historial.limpiar();
        cola.limpiar();
        pila.limpiar();

        actualizarListas();
        mostrarMensaje("Se limpió todo: campos, historial, cola y pila.");
        if (txtNumero1 != null) {
            txtNumero1.requestFocus();
        }
    }

    private void actualizarListas() {
        listHistorial.setItems(toObservable(historial.listar()));
        listCola.setItems(toObservable(cola.listar()));
        listPila.setItems(toObservable(pila.listar()));
    }

    private ObservableList<String> toObservable(List<Operacion> operaciones) {
        ObservableList<String> items = FXCollections.observableArrayList();
        for (Operacion op : operaciones) {
            items.add(op.toString());
        }
        return items;
    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
}
