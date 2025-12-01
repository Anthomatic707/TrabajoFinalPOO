package clases;

public class Clientes {
    
    private String Telefono, DNI, nombres, apellidos, correo, direccion;

    public Clientes(String DNI, String nombres, String apellidos, String direccion, String Telefono, String correo) {
        this.DNI = DNI;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.Telefono = Telefono;
        this.correo = correo;
    }

    public String getDNI() { return DNI; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getDireccion() { return direccion; } 
    public String getTelefono() { return Telefono; }
    public String getCorreo() { return correo; }

    public void setDNI(String DNI) { this.DNI = DNI; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setTelefono(String Telefono) { this.Telefono = Telefono; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String VerInfo() {
        return "Cliente: " + nombres + " " + apellidos + " (DNI: " + DNI + ")";
    }
}