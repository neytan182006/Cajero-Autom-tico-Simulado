# Cajero Automático Simulado

Simulación de cajero automático por consola para el curso de **Programación I**: login por número de cuenta + PIN, consulta de saldo, retiro, depósito, historial de transacciones y cambio de PIN.

## Estructura

```
src/
├── Cuenta.java             → POJO con saldo, PIN e historial, validaciones de negocio (fondos suficientes, montos positivos)
└── CajeroAutomatico.java   → login y menú de consola
```

## Cuentas de prueba

| Cuenta | PIN | Saldo inicial |
|---|---|---|
| 1001 | 1234 | 150000 |
| 1002 | 4321 | 50000 |

## Requisitos

JDK 17 o superior.

## Cómo ejecutarlo

```bash
javac -d bin src/*.java
java -cp bin CajeroAutomatico
```

> Compilado y verificado con `javac` sin errores.

## Capturas

_Pendiente: agregar capturas del menú en ejecución en `capturas/`._

## Licencia

MIT — ver [LICENSE](LICENSE).
