package ec.edu.espoch.javafxestructuras.Modelo.Objeto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Operacion {
    private float numUno;
    private float numDos;
    private float resultado;
    private String fechaHora;

    public Operacion() {
    }

    public Operacion(float numUno, float numDos) {
        this.numUno = numUno;
        this.numDos = numDos;
        this.fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    public float getNumUno() {
        return numUno;
    }

    public void setNumUno(float numUno) {
        this.numUno = numUno;
    }

    public float getNumDos() {
        return numDos;
    }

    public void setNumDos(float numDos) {
        this.numDos = numDos;
    }

    public float getResultado() {
        return resultado;
    }

    public void setResultado(float resultado) {
        this.resultado = resultado;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    @Override
    public String toString() {
        return String.format("%s  |  %.2f + %.2f = %.2f", fechaHora, numUno, numDos, resultado);
    }
}
