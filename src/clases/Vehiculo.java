package clases;

public class Vehiculo {
    private String codigoUnico;
    private String marca;
    private String modelo;
    private String color;
    private int anioFabricacion;
    private String tipo;
    private double precioBase;
    private String estado;

    public Vehiculo(String codigoUnico, String marca, String modelo, String color, int anioFabricacion, String tipo, double precioBase, String estado) {
        this.codigoUnico = codigoUnico;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.anioFabricacion = anioFabricacion;
        this.tipo = tipo;
        this.precioBase = precioBase;
        this.estado = estado;
    }

    public String getCodigoUnico() { return codigoUnico; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getColor() { return color; } // <--- Aquí está el que te faltaba
    public int getAnioFabricacion() { return anioFabricacion; } // <--- Aquí está el otro
    public String getTipo() { return tipo; }
    public double getPrecioBase() { return precioBase; }
    public String getEstado() { return estado; }

    public void setCodigoUnico(String codigoUnico) { this.codigoUnico = codigoUnico; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setColor(String color) { this.color = color; }
    public void setAnioFabricacion(int anioFabricacion) { this.anioFabricacion = anioFabricacion; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + color + ") - S/ " + precioBase;
    }
}