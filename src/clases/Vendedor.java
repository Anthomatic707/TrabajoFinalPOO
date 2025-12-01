package clases;

public class Vendedor extends Empleado {
    
    public Vendedor(String dni, String nombres, String apellidos, String usuario, String contrasena, String rol) {
        super(dni, nombres, apellidos, usuario, contrasena, rol);
    }

    @Override
    public String VerInfo() {
        return super.VerInfo() + " [Rol: Vendedor]";
    }
}