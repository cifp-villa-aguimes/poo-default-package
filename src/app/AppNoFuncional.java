package app;

// ❌ ERROR: Esta línea NO compilará porque CuentaBancaria está en el default package
// Java NO permite importar clases del default package desde paquetes nombrados
import CuentaBancaria;

/**
 * Clase principal de la aplicación
 * 
 * PROBLEMA DEMOSTRADO:
 * - Esta clase está en el paquete "app" (package app;)
 * - CuentaBancaria está en el default package (sin package)
 * - Java NO permite esta importación
 * 
 * SOLUCIONES:
 * 1. Mover CuentaBancaria al paquete app
 * 2. Mover CuentaBancaria a otro paquete (ej: bancos.canarias) e importarlo
 * 3. Mover App.java al default package (NO RECOMENDADO)
 */
public class AppNoFuncional {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Ejemplo de Default Package ===");
        System.out.println("Este código NO compilará debido al import incorrecto");
        System.out.println("Revisa el README.md para entender el problema\n");

        // ❌ Estas líneas NO compilarán mientras CuentaBancaria esté en default package
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.ingresar(100);

        System.out.println("Saldo actual: " + cuenta.getSaldo() + "€");

        // Demostración de modificadores de acceso:
        // cuenta.saldo; // ❌ ERROR: saldo es private
        cuenta.getSaldo(); // ✅ OK: getSaldo() es public
    }
}
