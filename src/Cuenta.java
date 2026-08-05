import java.util.ArrayList;
import java.util.List;

public class Cuenta {

    private final String numeroCuenta;
    private String pin;
    private double saldo;
    private final List<String> historial = new ArrayList<>();

    public Cuenta(String numeroCuenta, String pin, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.pin = pin;
        this.saldo = saldoInicial;
        historial.add("Apertura de cuenta con saldo inicial: " + saldoInicial);
    }

    public boolean validarPin(String pinIngresado) {
        return this.pin.equals(pinIngresado);
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<String> getHistorial() {
        return historial;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser positivo");
        }
        saldo += monto;
        historial.add("Deposito: +" + monto + " | Saldo: " + saldo);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser positivo");
        }
        if (monto > saldo) {
            throw new IllegalStateException("Fondos insuficientes");
        }
        saldo -= monto;
        historial.add("Retiro: -" + monto + " | Saldo: " + saldo);
    }

    public void cambiarPin(String nuevoPin) {
        this.pin = nuevoPin;
        historial.add("Cambio de PIN realizado");
    }
}
