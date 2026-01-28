package app;

/**
 * INFORMACIÓN SOBRE EL PROYECTO DIDÁCTICO
 * 
 * Este proyecto demuestra tres conceptos clave:
 * 
 * 1. DEFAULT PACKAGE: Por qué no se puede importar clases sin package
 * 2. PAQUETES JERÁRQUICOS: Los subpaquetes son INDEPENDIENTES
 * 3. COLISIÓN DE NOMBRES: Cómo resolver clases con el mismo nombre
 * 
 * ESTRUCTURA:
 * src/
 * ├── CuentaBancaria.java ← DEFAULT PACKAGE (problema)
 * ├── EstadoCuenta.java ← DEFAULT PACKAGE (problema)
 * ├── app/
 * │ ├── AppNoFuncional.java ← ❌ Intenta importar del default
 * │ ├── AppFuncional.java ← ✅ Importa correctamente
 * │ ├── AppInfo.java ← ℹ️ Este archivo
 * │ └── AppColisionNombres.java ← ⚠️ Colisión de nombres
 * └── bancos/
 * ├── EstadoCuenta.java ← package bancos;
 * ├── canarias/
 * │ ├── CuentaBancaria.java ← package bancos.canarias;
 * │ └── Cliente.java ← Cliente moderno
 * └── legacy/
 * └── Cliente.java ← Cliente legacy (colisiona)
 */
public class AppInfo {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║     Proyecto Didáctico: Paquetes en Java              ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        System.out.println("📁 ESTRUCTURA DEL PROYECTO:");
        System.out.println("   src/");
        System.out.println("   ├── CuentaBancaria.java      ← ❌ DEFAULT PACKAGE");
        System.out.println("   ├── EstadoCuenta.java        ← ❌ DEFAULT PACKAGE");
        System.out.println("   ├── app/");
        System.out.println("   │   ├── AppNoFuncional.java  ← ❌ No compila");
        System.out.println("   │   ├── AppFuncional.java    ← ✅ Compila");
        System.out.println("   │   ├── AppInfo.java         ← ℹ️ Este archivo");
        System.out.println("   │   └── AppColisionNombres.java ← ⚠️ Colisión");
        System.out.println("   └── bancos/");
        System.out.println("       ├── EstadoCuenta.java");
        System.out.println("       ├── canarias/");
        System.out.println("       │   ├── CuentaBancaria.java");
        System.out.println("       │   └── Cliente.java     ← Cliente moderno");
        System.out.println("       └── legacy/");
        System.out.println("           └── Cliente.java     ← Cliente legacy\n");

        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("🔑 CONCEPTO 1: Default Package");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("   Las clases SIN declaración 'package' no pueden importarse");
        System.out.println("   desde paquetes con nombre. Ver: AppNoFuncional.java\n");

        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("🔑 CONCEPTO 2: Paquetes Jerárquicos");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("   'bancos.canarias' NO hereda de 'bancos'.");
        System.out.println("   Son paquetes COMPLETAMENTE INDEPENDIENTES.");
        System.out.println("   CuentaBancaria DEBE importar: import bancos.EstadoCuenta;\n");

        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("🔑 CONCEPTO 3: Colisión de Nombres");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("   Dos clases 'Cliente' en paquetes diferentes:");
        System.out.println("   - bancos.canarias.Cliente (moderno)");
        System.out.println("   - bancos.legacy.Cliente (legacy)");
        System.out.println("   Solución: Usar nombre completamente cualificado.\n");

        System.out.println("▶️ ARCHIVOS PARA EJECUTAR:");
        System.out.println("   • AppFuncional.java        → Ejemplo básico funcional");
        System.out.println("   • AppColisionNombres.java  → Ejemplo de colisión");
    }
}
