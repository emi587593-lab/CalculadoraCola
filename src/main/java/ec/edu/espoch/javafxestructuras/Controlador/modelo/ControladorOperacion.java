package ec.edu.espoch.javafxestructuras.Controlador.modelo;

import ec.edu.espoch.javafxestructuras.Modelo.Implementacion.Operaciones;
import ec.edu.espoch.javafxestructuras.Modelo.Acceso.InterfazOperacion;
import ec.edu.espoch.javafxestructuras.Modelo.Objeto.Operacion;

public class ControladorOperacion {

    private final InterfazOperacion interfazOperacion;

    public ControladorOperacion() {
        this.interfazOperacion = new Operaciones();
    }

    public Operacion calcular(String uno, String dos) throws IllegalArgumentException {
        if (uno == null || uno.trim().isEmpty() || dos == null || dos.trim().isEmpty()) {
            throw new IllegalArgumentException("Completa ambos campos para calcular.");
        }

        try {
            float numUno = Float.parseFloat(uno.trim().replace(',', '.'));
            float numDos = Float.parseFloat(dos.trim().replace(',', '.'));

            Operacion operacion = new Operacion(numUno, numDos);
            interfazOperacion.sumar(operacion);
            return operacion;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ingresa valores numéricos válidos.");
        }
    }
}
