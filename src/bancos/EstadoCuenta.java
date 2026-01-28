package bancos; // ✅ Paquete bancos

/**
 * ✅ VERSIÓN CORRECTA: Enum en el paquete 'bancos'
 * 
 * Este enum está organizado en el paquete 'bancos'
 * Puede ser importado desde cualquier otro paquete usando:
 * import bancos.EstadoCuenta;
 * 
 * DEMOSTRACIÓN DE PAQUETES JERÁRQUICOS:
 * - EstadoCuenta está en 'bancos' (paquete padre)
 * - CuentaBancaria está en 'bancos.canarias' (subpaquete)
 * - CuentaBancaria debe importar EstadoCuenta desde 'bancos'
 * 
 * Los enums son tipos especiales que definen un conjunto fijo de constantes
 */
public enum EstadoCuenta {
    ABIERTA, // La cuenta está activa y operativa
    BLOQUEADA // La cuenta está bloqueada, no se permiten operaciones
}
