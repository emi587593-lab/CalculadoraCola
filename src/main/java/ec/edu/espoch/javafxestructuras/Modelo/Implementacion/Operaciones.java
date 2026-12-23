package ec.edu.espoch.javafxestructuras.Modelo.Implementacion;

import ec.edu.espoch.javafxestructuras.Modelo.Acceso.InterfazOperacion;
import ec.edu.espoch.javafxestructuras.Modelo.Objeto.Operacion;

public class Operaciones implements InterfazOperacion {

    @Override
    public float sumar(Operacion operacion) {
        float resultado = operacion.getNumUno() + operacion.getNumDos();
        operacion.setResultado(resultado);
        return resultado;
    }
}
