package app;

// ✅ CORRECTO: Importar desde paquetes jerárquicos
import bancos.EstadoCuenta; // Del paquete 'bancos'
import bancos.canarias.CuentaBancaria; // Del subpaquete 'bancos.canarias'

/**
 * ✅ EJEMPLO FUNCIONAL - Esta versión SÍ compila correctamente
 * 
 * SOLUCIÓN IMPLEMENTADA:
 * - EstadoCuenta está en el paquete 'bancos'
 * - CuentaBancaria está en el paquete 'bancos.canarias'
 * - App está en el paquete 'app'
 * 
 * NOTA IMPORTANTE SOBRE PAQUETES JERÁRQUICOS:
 * Aunque 'bancos.canarias' parece un "hijo" de 'bancos',
 * en Java son paquetes COMPLETAMENTE INDEPENDIENTES.
 * Por eso CuentaBancaria debe importar EstadoCuenta explícitamente.
 * 
 * Esta es la FORMA CORRECTA de organizar un proyecto Java
 */
public class AppFuncional {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║  Ejemplo CORRECTO - Paquetes jerárquicos  ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        System.out.println("📦 Estructura de paquetes:");
        System.out.println("   └── bancos/");
        System.out.println("       ├── EstadoCuenta.java");
        System.out.println("       └── canarias/");
        System.out.println("           └── CuentaBancaria.java\n");

        // ✅ Crear cuenta con saldo inicial
        CuentaBancaria cuenta = new CuentaBancaria(1000.0);
        cuenta.mostrarInfo();

        // ✅ Realizar operaciones
        System.out.println("\n--- Operaciones ---");
        cuenta.ingresar(500);
        cuenta.retirar(200);
        cuenta.ingresar(100);

        System.out.println("\n--- Intentar acceder a campos privados ---");
        // cuenta.saldo = 9999; // ❌ ERROR DE COMPILACIÓN: saldo es private
        // cuenta.estado = EstadoCuenta.BLOQUEADA; // ❌ ERROR: estado es private

        // ✅ Acceso correcto mediante getters
        System.out.println("Saldo actual (mediante getter): " + cuenta.getSaldo() + "€");
        System.out.println("Estado actual (mediante getter): " + cuenta.getEstado());

        // ✅ Usando EstadoCuenta directamente (importado de bancos.EstadoCuenta)
        System.out.println("¿Cuenta bloqueada? " + (cuenta.getEstado() == EstadoCuenta.BLOQUEADA));

        System.out.println("\n--- Demostración de bloqueo ---");
        cuenta.bloquear();
        cuenta.ingresar(100); // No permitirá la operación
        cuenta.desbloquear();
        cuenta.ingresar(100); // Ahora sí funciona

        System.out.println("\n--- Estado final ---");
        cuenta.mostrarInfo();

        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║  LECCIONES APRENDIDAS:                                 ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║  ✅ Siempre usa paquetes nombrados                     ║");
        System.out.println("║  ✅ Los subpaquetes son independientes del padre       ║");
        System.out.println("║  ✅ Importa explícitamente desde paquetes padre/hijo   ║");
        System.out.println("║  ✅ Usa private para encapsulación                     ║");
        System.out.println("║  ✅ Organiza clases en paquetes lógicos                ║");
        System.out.println("║  ❌ NUNCA uses el default package                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }
}
