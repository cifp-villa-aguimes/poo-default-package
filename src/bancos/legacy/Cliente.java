package bancos.legacy;

/**
 * Cliente del sistema LEGACY (antiguo) del banco
 * 
 * NOTA: Esta clase tiene el mismo nombre que bancos.canarias.Cliente
 * Esto demuestra una COLISIÓN DE NOMBRES que debemos resolver.
 * 
 * En sistemas reales, es común tener que integrar código antiguo (legacy)
 * con código nuevo, y pueden existir clases con el mismo nombre.
 */
public class Cliente {

    // El sistema legacy solo guardaba código y nombre
    private int codigo;
    private String nombreCompleto;

    public Cliente(int codigo, String nombreCompleto) {
        this.codigo = codigo;
        this.nombreCompleto = nombreCompleto;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    @Override
    public String toString() {
        return "[LEGACY] Cliente #" + codigo + ": " + nombreCompleto;
    }
}
