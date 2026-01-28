package bancos.canarias; // ✅ Subpaquete bancos.canarias

// ✅ IMPORTANTE: Aunque estamos en un subpaquete de 'bancos',
// debemos importar explícitamente las clases del paquete padre.
// Java NO importa automáticamente clases de paquetes padre/hijo.
import bancos.EstadoCuenta;

/**
 * ✅ VERSIÓN CORRECTA: Clase en el paquete 'bancos.canarias'
 * 
 * Esta clase demuestra:
 * 1. Uso de paquetes jerárquicos (bancos.canarias)
 * 2. Importación de clases de un paquete padre (bancos.EstadoCuenta)
 * 3. Los subpaquetes NO tienen acceso automático al paquete padre
 * 
 * Puede ser importada usando:
 * import bancos.canarias.CuentaBancaria;
 * 
 * NOTA IMPORTANTE:
 * Aunque 'bancos.canarias' parece un "hijo" de 'bancos',
 * en Java son paquetes COMPLETAMENTE INDEPENDIENTES.
 * Por eso necesitamos el import explícito de EstadoCuenta.
 */
public class CuentaBancaria {

    // MODIFICADOR: private - Solo accesible dentro de esta clase
    private double saldo;

    // MODIFICADOR: private - Encapsulación completa del estado
    // Nota: EstadoCuenta viene del paquete 'bancos' (importado arriba)
    private EstadoCuenta estado;

    // MODIFICADOR: public - Accesible desde cualquier lugar
    public CuentaBancaria() {
        this(0);
    }

    public CuentaBancaria(double saldo) {
        this(saldo, EstadoCuenta.ABIERTA);
    }

    public CuentaBancaria(double saldo, EstadoCuenta estado) {
        this.saldo = saldo;
        this.estado = estado;
    }

    /**
     * Ingresa dinero en la cuenta
     * 
     * @param cantidad Cantidad a ingresar
     */
    public void ingresar(double cantidad) {
        if (estado == EstadoCuenta.BLOQUEADA) {
            System.out.println("❌ Cuenta bloqueada. No se puede ingresar dinero.");
        } else if (cantidad <= 0) {
            System.out.println("❌ La cantidad debe ser positiva.");
        } else {
            this.saldo += cantidad;
            System.out.println("✅ Ingreso: +" + cantidad + "€. Saldo: " + this.saldo + "€");
        }
    }

    /**
     * Retira dinero de la cuenta
     * 
     * @param cantidad Cantidad a retirar
     */
    public void retirar(double cantidad) {
        if (estado == EstadoCuenta.BLOQUEADA) {
            System.out.println("❌ Cuenta bloqueada. No se puede retirar dinero.");
        } else if (cantidad <= 0) {
            System.out.println("❌ La cantidad debe ser positiva.");
        } else if (cantidad > saldo) {
            System.out.println("❌ Saldo insuficiente. Saldo actual: " + this.saldo + "€");
        } else {
            this.saldo -= cantidad;
            System.out.println("✅ Retirada: -" + cantidad + "€. Saldo: " + this.saldo + "€");
        }
    }

    // Getter público - ÚNICA forma de acceder al saldo desde fuera
    public double getSaldo() {
        return saldo;
    }

    /**
     * Bloquea la cuenta, impidiendo operaciones
     */
    public void bloquear() {
        this.estado = EstadoCuenta.BLOQUEADA;
        System.out.println("🔒 Cuenta bloqueada.");
    }

    /**
     * Desbloquea la cuenta, permitiendo operaciones
     */
    public void desbloquear() {
        this.estado = EstadoCuenta.ABIERTA;
        System.out.println("🔓 Cuenta desbloqueada.");
    }

    public EstadoCuenta getEstado() {
        return estado;
    }

    /**
     * Muestra información de la cuenta
     */
    public void mostrarInfo() {
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🏦 Cuenta Bancaria de Canarias");
        System.out.println("💰 Saldo: " + saldo + "€");
        System.out.println("📊 Estado: " + estado);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
}
