package clases;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Venta {
    private String codigoVenta;
    private Cotizacion cotizacion;
    private LocalDateTime fechaVenta;
    private ArrayList<Pago> listaPagos; 

    public Venta(String codigoVenta, Cotizacion cotizacion) {
        this.codigoVenta = codigoVenta;
        this.cotizacion = cotizacion;
        this.fechaVenta = LocalDateTime.now();
        this.listaPagos = new ArrayList<>();
    }

    public void registrarPago(double monto, String metodo) {
        listaPagos.add(new Pago(monto, metodo));
    }

    public double getMontoPagado() {
        double total = 0;
        for (Pago p : listaPagos) {
            total += p.getMonto();
        }
        return total;
    }

    public double getSaldoPendiente() {
        return cotizacion.getPrecioFinal() - getMontoPagado();
    }

    public boolean estaPagadaTotalmente() {
        return getSaldoPendiente() <= 0.01; 
    }

    public String getCodigoVenta() { return codigoVenta; }
    public Cotizacion getCotizacion() { return cotizacion; }
    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public ArrayList<Pago> getListaPagos() { return listaPagos; }

    public String getDetalleVenta() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        StringBuilder sb = new StringBuilder();
        
        sb.append("=== RESUMEN DE VENTA ===\n")
          .append("CÓDIGO: ").append(codigoVenta).append("\n")
          .append("FECHA: ").append(fechaVenta.format(fmt)).append("\n")
          .append("CLIENTE: ").append(cotizacion.getCliente().getNombres()).append("\n")
          .append("VEHÍCULO: ").append(cotizacion.getVehiculo().getModelo()).append("\n")
          .append("------------------------------\n")
          .append("TOTAL A PAGAR: S/ ").append(String.format("%.2f", cotizacion.getPrecioFinal())).append("\n")
          .append("TOTAL ABONADO: S/ ").append(String.format("%.2f", getMontoPagado())).append("\n")
          .append("PENDIENTE:     S/ ").append(String.format("%.2f", getSaldoPendiente())).append("\n")
          .append("------------------------------\n")
          .append("HISTORIAL DE PAGOS:\n")
          .append(obtenerResumenPagos())
          .append("------------------------------\n")
          .append("ESTADO: ").append(estaPagadaTotalmente() ? "CANCELADO (PAGADO)" : "DEUDA PENDIENTE");
          
        return sb.toString();
    }

    public String generarBoleta() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        return "**********************************************\n" +
               "           CONCESIONARIA 'AUTO-POO'           \n" +
               "          RUC: 20123456789  |  Lima-Perú      \n" +
               "**********************************************\n" +
               " BOLETA DE VENTA ELECTRÓNICA: " + codigoVenta + "\n" +
               " FECHA DE EMISIÓN: " + fechaVenta.format(fmt) + "\n" +
               " VENDEDOR: " + cotizacion.getNombreVendedor() + "\n" +
               "**********************************************\n" +
               " CLIENTE: " + cotizacion.getCliente().getNombres() + " " + cotizacion.getCliente().getApellidos() + "\n" +
               " DNI/RUC: " + cotizacion.getCliente().getDNI() + "\n" +
               " DIRECCIÓN: " + cotizacion.getCliente().getDireccion() + "\n" +
               "----------------------------------------------\n" +
               " DESCRIPCIÓN                     IMPORTE      \n" +
               "----------------------------------------------\n" +
               " VEHÍCULO: " + cotizacion.getVehiculo().getMarca() + " " + cotizacion.getVehiculo().getModelo() + "\n" +
               " AÑO: " + cotizacion.getVehiculo().getAnioFabricacion() + " | COLOR: " + cotizacion.getVehiculo().getColor() + "\n" +
               "\n" +
               " PRECIO BASE:                 S/ " + String.format("%10.2f", cotizacion.getVehiculo().getPrecioBase()) + "\n" +
               " DESCUENTO APLICADO:          S/ " + String.format("%10.2f", cotizacion.getVehiculo().getPrecioBase() - cotizacion.getPrecioFinal()) + "\n" +
               "----------------------------------------------\n" +
               " TOTAL A PAGAR:               S/ " + String.format("%10.2f", cotizacion.getPrecioFinal()) + "\n" +
               "==============================================\n" +
               " PAGOS REGISTRADOS: \n" +
               obtenerResumenPagos() + 
               "==============================================\n" +
               " SALDO PENDIENTE:             S/ " + String.format("%10.2f", getSaldoPendiente()) + "\n" +
               "**********************************************\n" +
               "      ¡GRACIAS POR SU PREFERENCIA!           \n";
    }

    private String obtenerResumenPagos() {
        StringBuilder sb = new StringBuilder();
        for (Pago p : listaPagos) {
            sb.append(" - ").append(p.toString()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return codigoVenta + " | " + cotizacion.getCliente().getNombres() + " (Deuda: S/" + getSaldoPendiente() + ")";
    }
}