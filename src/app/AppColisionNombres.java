package app;

// ═══════════════════════════════════════════════════════════════════════════
// PROBLEMA: Colisión de nombres
// ═══════════════════════════════════════════════════════════════════════════
// 
// Tenemos DOS clases llamadas "Cliente":
//   - bancos.canarias.Cliente  (sistema moderno)
//   - bancos.legacy.Cliente    (sistema antiguo)
//
// ❌ NO podemos hacer esto:
//    import bancos.canarias.Cliente;
//    import bancos.legacy.Cliente;    // ERROR: Cliente ya está definido
//
// ═══════════════════════════════════════════════════════════════════════════

// SOLUCIÓN: Importamos UNA y usamos nombre completo para la otra
import bancos.canarias.Cliente; // Esta la importamos normalmente

/**
 * Ejemplo de COLISIÓN DE NOMBRES en Java
 * 
 * Cuando dos clases tienen el mismo nombre pero están en paquetes diferentes,
 * debemos usar el NOMBRE COMPLETO (fully qualified name) para distinguirlas.
 */
public class AppColisionNombres {

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║         COLISIÓN DE NOMBRES EN JAVA                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        // ─────────────────────────────────────────────────────────────────────
        // SOLUCIÓN 1: Importar una clase y usar nombre completo para la otra
        // ─────────────────────────────────────────────────────────────────────

        System.out.println("📌 SOLUCIÓN 1: Import + Nombre completo\n");

        // Cliente moderno (usamos el import)
        Cliente clienteModerno = new Cliente("12345678A", "María García", "maria@email.com");

        // Cliente legacy (usamos nombre completo porque no lo importamos)
        bancos.legacy.Cliente clienteLegacy = new bancos.legacy.Cliente(1001, "Juan Pérez López");

        System.out.println(clienteModerno);
        System.out.println(clienteLegacy);

        // ─────────────────────────────────────────────────────────────────────
        // SOLUCIÓN 2: Usar nombre completo para AMBAS clases
        // ─────────────────────────────────────────────────────────────────────

        System.out.println("\n📌 SOLUCIÓN 2: Nombre completo para ambas\n");

        // Sin usar imports, especificamos el paquete completo
        bancos.canarias.Cliente otroModerno = new bancos.canarias.Cliente("87654321B", "Pedro Ruiz", "pedro@email.com");
        bancos.legacy.Cliente otroLegacy = new bancos.legacy.Cliente(1002, "Ana Martínez Sánchez");

        System.out.println(otroModerno);
        System.out.println(otroLegacy);

        // ─────────────────────────────────────────────────────────────────────
        // Ejemplo práctico: Migración de datos
        // ─────────────────────────────────────────────────────────────────────

        System.out.println("\n📌 EJEMPLO: Migrar cliente del sistema legacy al moderno\n");

        bancos.legacy.Cliente clienteAntiguo = new bancos.legacy.Cliente(2001, "Carlos López García");
        System.out.println("Origen:  " + clienteAntiguo);

        // Migramos al sistema nuevo (en un caso real, generaríamos DNI y email)
        Cliente clienteMigrado = new Cliente(
                "PENDIENTE", // DNI pendiente de verificar
                clienteAntiguo.getNombreCompleto(), // Nombre del sistema legacy
                "sin.email@temporal.com" // Email temporal
        );
        System.out.println("Destino: " + clienteMigrado);

        // ─────────────────────────────────────────────────────────────────────
        // Resumen
        // ─────────────────────────────────────────────────────────────────────

        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║  RESUMEN                                                  ║");
        System.out.println("╠═══════════════════════════════════════════════════════════╣");
        System.out.println("║  Cuando dos clases tienen el mismo nombre:                ║");
        System.out.println("║                                                           ║");
        System.out.println("║  ✅ Importa UNA y usa nombre completo para la otra        ║");
        System.out.println("║  ✅ O usa nombre completo para AMBAS                      ║");
        System.out.println("║  ❌ NO puedes importar las dos con import                 ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
    }
}
