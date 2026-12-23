package ec.edu.espoch.javafxestructuras.Controlador.modelo;

import ec.edu.espoch.javafxestructuras.Modelo.Objeto.Operacion;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Cola {

    private Queue<Operacion> cola;

    public Cola() {
        cola = new ArrayDeque<>();
    }

    public void encolar(Operacion operacion) {
        cola.offer(operacion);
    }

    public Operacion desencolar() {
        return cola.poll();
    }

    public Operacion frente() {
        return cola.peek();
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }

    public int tamanio() {
        return cola.size();
    }

    public void limpiar() {
        cola.clear();
    }

    public List<Operacion> listar() {
        return new ArrayList<>(cola);
    }
}
