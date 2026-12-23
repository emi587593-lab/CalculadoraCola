package ec.edu.espoch.javafxestructuras.Controlador.modelo;

import ec.edu.espoch.javafxestructuras.Modelo.Objeto.Operacion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Historial {

    private final List<Operacion> operaciones;

    public Historial() {
        this.operaciones = new ArrayList<>();
    }

    public void agregar(Operacion operacion) {
        operaciones.add(operacion);
    }

    public void limpiar() {
        operaciones.clear();
    }

    public int tamanio() {
        return operaciones.size();
    }

    public List<Operacion> listar() {
        return Collections.unmodifiableList(operaciones);
    }
}
