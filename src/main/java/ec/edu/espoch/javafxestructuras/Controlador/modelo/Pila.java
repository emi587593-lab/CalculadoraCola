package ec.edu.espoch.javafxestructuras.Controlador.modelo;

import ec.edu.espoch.javafxestructuras.Modelo.Objeto.Operacion;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Pila {

    private Deque<Operacion> pila;

    public Pila() {
        pila = new ArrayDeque<>();
    }

    public void apilar(Operacion operacion) {
        pila.push(operacion);
    }

    public Operacion desapilar() {
        return pila.poll();
    }

    public Operacion cima() {
        return pila.peek();
    }

    public boolean estaVacia() {
        return pila.isEmpty();
    }

    public int tamanio() {
        return pila.size();
    }

    public void limpiar() {
        pila.clear();
    }

    public List<Operacion> listar() {
        return new ArrayList<>(pila);
    }
}
