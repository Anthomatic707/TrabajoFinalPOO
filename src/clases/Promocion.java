package clases;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Promocion {
    private String nombre;
    private String tipo; 
    private double monto;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private boolean activa;

    public Promocion(String nombre, String tipo, double monto, LocalDate fechaInicio, LocalDate fechaFin, boolean activa) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.monto = monto;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.activa = activa;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    public double aplicarDescuento(double precioBase) {
        if (!isActiva()) return 0.0;
        
        if (tipo.equalsIgnoreCase("PORCENTAJE")) {
            return precioBase * (monto / 100.0);
        } else {
            return Math.min(monto, precioBase); 
        }
    }
    
    public String getPeriodoVigencia() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fechaInicio.format(formatter) + " - " + fechaFin.format(formatter);
    }
    
    @Override
    public String toString() {
        return String.format("%s | %s | %.2f | %s", 
                           nombre, tipo, monto, getPeriodoVigencia());
    }
    
}
