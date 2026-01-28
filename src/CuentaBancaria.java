// ⚠️ NOTA IMPORTANTE: Esta clase NO tiene declaración de package
// Por lo tanto, está en el DEFAULT PACKAGE (paquete sin nombre)
// Esto NO es una buena práctica en Java

/**
 * Clase CuentaBancaria - Ejemplo de clase en el default package
 * 
 * PROBLEMA: Al estar en el default package, NO puede ser importada
 * desde clases que estén en paquetes nombrados (como app.App)
 * 
 * SOLUCIÓN: Agregar una declaración de package, por ejemplo:
 * package bancos.canarias; o package app;
 */
public class CuentaBancaria {

    // MODIFICADOR: private - Solo accesible dentro de esta clase
    private double saldo;

    // MODIFICADOR: default (sin palabra clave) - Accesible en el mismo paquete
    // Como estamos en default package, solo otras clases en default package pueden
    // acceder
    EstadoCuenta estado = EstadoCuenta.ABIERTA;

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

    // Método público para modificar el saldo
    public void ingresar(double cantidad) {
        if (estado == EstadoCuenta.BLOQUEADA) {
            System.out.println("La cuenta está bloqueada. No se puede ingresar dinero.");
        } else {
            this.saldo += cantidad;
            System.out.println("Ingreso realizado. Saldo actual: " + this.saldo + "€");
        }
    }

    // Método público para retirar dinero
    public void retirar(double cantidad) {
        if (estado == EstadoCuenta.BLOQUEADA) {
            System.out.println("La cuenta está bloqueada. No se puede retirar dinero.");
        } else if (cantidad > saldo) {
            System.out.println("Saldo insuficiente. Saldo actual: " + this.saldo + "€");
        } else {
            this.saldo -= cantidad;
            System.out.println("Retirada realizada. Saldo actual: " + this.saldo + "€");
        }
    }

    // Getter público - permite leer el saldo desde fuera
    public double getSaldo() {
        return saldo;
    }

    // Método para bloquear la cuenta
    public void bloquear() {
        this.estado = EstadoCuenta.BLOQUEADA;
        System.out.println("Cuenta bloqueada.");
    }

    // Método para desbloquear la cuenta
    public void desbloquear() {
        this.estado = EstadoCuenta.ABIERTA;
        System.out.println("Cuenta desbloqueada.");
    }

    public EstadoCuenta getEstado() {
        return estado;
    }
}
