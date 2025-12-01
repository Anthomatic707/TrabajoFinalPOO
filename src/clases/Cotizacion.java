package clases;

import java.time.LocalDate;

public class Cotizacion {
    private String codigoCotizacion;
    private Clientes cliente;
    private Vehiculo vehiculo;
    private Promocion promocion;
    private String nombreVendedor; 
    private double precioFinal;
    private LocalDate fecha;

    public Cotizacion(String codigo, Clientes cliente, Vehiculo vehiculo, Promocion promocion, String nombreVendedor) {
        this.codigoCotizacion = codigo;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.promocion = promocion;
        this.nombreVendedor = nombreVendedor;
        this.fecha = LocalDate.now();
        calcularPrecioFinal();
    }

    private void calcularPrecioFinal() {
        double precioBase = vehiculo.getPrecioBase();
        if (promocion != null && promocion.isActiva()) {
            double descuento = promocion.aplicarDescuento(precioBase);
            this.precioFinal = precioBase - descuento;
        } else {
            this.precioFinal = precioBase;
        }
    }

    public String generarResumen() {
        String textoPromo = (promocion != null) ? promocion.getNombre() : "Ninguna";
        
        return "=== COTIZACIÓN: " + codigoCotizacion + " ===\n" +
               "FECHA: " + fecha + "\n" +
               "VENDEDOR: " + nombreVendedor + "\n" +
               "-----------------------------------\n" +
               "CLIENTE: " + cliente.getNombres() + " " + cliente.getApellidos() + "\n" +
               "DNI: " + cliente.getDNI() + "\n" +
               "-----------------------------------\n" +
               "VEHÍCULO: " + vehiculo.getMarca() + " " + vehiculo.getModelo() + "\n" +
               "PRECIO BASE: S/ " + vehiculo.getPrecioBase() + "\n" +
               "PROMOCIÓN: " + textoPromo + "\n" +
               "-----------------------------------\n" +
               "TOTAL A PAGAR: S/ " + String.format("%.2f", precioFinal);
    }

    public String getCodigoCotizacion() {
        return codigoCotizacion;
    }

    public Clientes getCliente() {
        return cliente;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Promocion getPromocion() {
        return promocion;
    }

    public String getNombreVendedor() {
        return nombreVendedor;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }
}