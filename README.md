# Paquetes, Encapsulación y Modificadores de Acceso en Java

> **Módulo:** Programación · **Ciclos:** DAW / DAM  
> **Unidad:** Programación Orientada a Objetos

---

## 🎯 Objetivo

Entender por qué **no se puede importar clases del paquete predeterminado** (default package) y cómo usar correctamente los **modificadores de acceso** para la **encapsulación**.

---

## 📁 Estructura del Proyecto

```
src/
├── CuentaBancaria.java          ← DEFAULT PACKAGE (sin package)
├── EstadoCuenta.java            ← DEFAULT PACKAGE (sin package)
│
├── app/
│   ├── AppNoFuncional.java      ← ❌ Intenta importar del default package
│   ├── AppFuncional.java        ← ✅ Importa correctamente de bancos.*
│   ├── AppInfo.java             ← ℹ️ Información sobre la solución
│   └── AppColisionNombres.java  ← ⚠️ Ejemplo de colisión de nombres
│
└── bancos/
    ├── EstadoCuenta.java        ← package bancos;
    ├── canarias/
    │   ├── CuentaBancaria.java  ← package bancos.canarias;
    │   └── Cliente.java         ← Colisiona con bancos.legacy.Cliente
    └── legacy/
        └── Cliente.java         ← Colisiona con bancos.canarias.Cliente
```

---

## ❌ El Problema: Default Package

### ¿Qué es?

Cuando una clase **no tiene declaración `package`**, pertenece al **paquete predeterminado** (default package).

```java
// Sin package = default package ❌
public class CuentaBancaria {
    // ...
}
```

### ¿Por qué no funciona?

Java **no permite importar** clases del default package desde paquetes con nombre:

```java
package app;

import CuentaBancaria;  // ❌ ERROR: no se puede importar del default package

public class AppNoFuncional {
    CuentaBancaria cuenta = new CuentaBancaria();  // ❌ No compilará
}
```

**Error de compilación:**

```
error: cannot find symbol
import CuentaBancaria;
       ^
```

---

## ✅ La Solución: Usar Paquetes

### Organizar clases en paquetes con nombre

```java
package bancos;  // ✅ Declaración de paquete

public enum EstadoCuenta {
    ABIERTA,
    BLOQUEADA
}
```

```java
package bancos.canarias;  // ✅ Subpaquete

import bancos.EstadoCuenta;  // ✅ Import del paquete padre

public class CuentaBancaria {
    private EstadoCuenta estado;
    // ...
}
```

### Importar correctamente

```java
package app;

import bancos.EstadoCuenta;            // ✅ Del paquete bancos
import bancos.canarias.CuentaBancaria; // ✅ Del subpaquete bancos.canarias

public class AppFuncional {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(1000);  // ✅ Funciona
    }
}
```

> ⚠️ **Importante:** Los subpaquetes son **independientes** del paquete padre. `bancos.canarias` debe importar explícitamente de `bancos`.

---

## 🔐 Modificadores de Acceso

| Modificador | Misma clase | Mismo paquete | Subclase | Cualquier clase |
| ----------- | :---------: | :-----------: | :------: | :-------------: |
| `private`   |     ✅      |      ❌       |    ❌    |       ❌        |
| _(default)_ |     ✅      |      ✅       |    ❌    |       ❌        |
| `protected` |     ✅      |      ✅       |    ✅    |       ❌        |
| `public`    |     ✅      |      ✅       |    ✅    |       ✅        |

### Ejemplo de encapsulación

```java
public class CuentaBancaria {

    private double saldo;           // Solo accesible en esta clase
    private EstadoCuenta estado;    // Solo accesible en esta clase

    public double getSaldo() {      // Accesible desde cualquier lugar
        return saldo;
    }

    public void ingresar(double cantidad) {  // Método público
        if (estado != EstadoCuenta.BLOQUEADA && cantidad > 0) {
            this.saldo += cantidad;
        }
    }
}
```

**Uso desde otra clase:**

```java
CuentaBancaria cuenta = new CuentaBancaria(100);

cuenta.saldo = 9999;        // ❌ ERROR: saldo es private
cuenta.getSaldo();          // ✅ OK: getSaldo() es public
cuenta.ingresar(50);        // ✅ OK: ingresar() es public
```

---

## ▶️ Cómo Probar

### Compilar y ver el error (ejemplo que NO funciona)

```bash
cd src
javac app/AppNoFuncional.java
# Error: cannot find symbol - import CuentaBancaria
```

### Compilar y ejecutar (ejemplo que SÍ funciona)

```bash
cd src
javac bancos/EstadoCuenta.java bancos/canarias/CuentaBancaria.java app/AppFuncional.java
java app.AppFuncional
```

---

## 💡 Reglas de Oro

| ❌ NO hagas                    | ✅ SÍ haz                        |
| ------------------------------ | -------------------------------- |
| Dejar clases sin package       | Declarar siempre un `package`    |
| Usar atributos `public`        | Usar `private` + getters/setters |
| Poner todo en el mismo paquete | Organizar en paquetes lógicos    |

---

## ⚠️ Colisión de Nombres

### El problema

Cuando **dos clases tienen el mismo nombre** en paquetes diferentes, no podemos importar ambas:

```java
import bancos.canarias.Cliente;
import bancos.legacy.Cliente;    // ❌ ERROR: Cliente ya está definido
```

### Solución 1: Importar una, nombre completo para la otra

```java
import bancos.canarias.Cliente;  // Importamos esta

public class App {
    public static void main(String[] args) {
        // Clase importada: usamos nombre simple
        Cliente clienteModerno = new Cliente("12345678A", "María", "maria@email.com");

        // Clase NO importada: usamos nombre completo
        bancos.legacy.Cliente clienteLegacy = new bancos.legacy.Cliente(1001, "Juan Pérez");
    }
}
```

### Solución 2: Nombre completo para ambas

```java
// Sin imports de Cliente

public class App {
    public static void main(String[] args) {
        bancos.canarias.Cliente moderno = new bancos.canarias.Cliente("12345678A", "María", "m@email.com");
        bancos.legacy.Cliente legacy = new bancos.legacy.Cliente(1001, "Juan Pérez");
    }
}
```

> 📌 Ver ejemplo completo en `src/app/AppColisionNombres.java`

---

## 📚 Recursos

- [Oracle: Paquetes en Java](https://docs.oracle.com/javase/tutorial/java/package/)
- [Oracle: Control de Acceso](https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html)
