// ⚠️ NOTA IMPORTANTE: Este enum NO tiene declaración de package
// Por lo tanto, está en el DEFAULT PACKAGE (paquete sin nombre)

/**
 * Enum EstadoCuenta - Representa los estados posibles de una cuenta bancaria
 * 
 * PROBLEMA: Al estar en el default package, NO puede ser importado
 * desde clases en paquetes nombrados
 * 
 * Los enums son tipos especiales que definen un conjunto fijo de constantes
 */
public enum EstadoCuenta {
    ABIERTA, // La cuenta está activa y operativa
    BLOQUEADA // La cuenta está bloqueada, no se permiten operaciones
}
