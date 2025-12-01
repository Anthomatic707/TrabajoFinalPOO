package clases;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pago {
    private double monto;
    private String metodo;
    private LocalDate fecha;

    public Pago(double monto, String metodo) {
        this.monto = monto;
        this.metodo = metodo;
        this.fecha = LocalDate.now();
    }

    public double getMonto() { return monto; }
    
    @Override
    public String toString() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + 
               " - S/ " + String.format("%.2f", monto) + " (" + metodo + ")";
    }
}