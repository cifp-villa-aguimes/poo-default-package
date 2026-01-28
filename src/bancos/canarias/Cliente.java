package bancos.canarias;

/**
 * Cliente del sistema moderno de Bancos Canarias
 * 
 * NOTA: Esta clase tiene el mismo nombre que bancos.legacy.Cliente
 * Esto demuestra una COLISIÓN DE NOMBRES que debemos resolver.
 */
public class Cliente {

    private String dni;
    private String nombre;
    private String email;

    public Cliente(String dni, String nombre, String email) {
        this.dni = dni;
        this.nombre = nombre;
        this.email = email;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "[MODERNO] Cliente: " + nombre + " (" + dni + ") - " + email;
    }
}
