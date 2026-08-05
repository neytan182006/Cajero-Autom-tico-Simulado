import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CajeroAutomatico {

    private static final Map<String, Cuenta> CUENTAS = new HashMap<>();
    private static final Scanner TECLADO = new Scanner(System.in);

    static {
        // Cuentas de prueba: numero de cuenta -> Cuenta(numero, pin, saldoInicial)
        CUENTAS.put("1001", new Cuenta("1001", "1234", 150000));
        CUENTAS.put("1002", new Cuenta("1002", "4321", 50000));
    }

    public static void main(String[] args) {
        System.out.println("=== CAJERO AUTOMATICO SIMULADO ===");
        System.out.print("Numero de cuenta: ");
        String numeroCuenta = TECLADO.nextLine().trim();
        System.out.print("PIN: ");
        String pin = TECLADO.nextLine().trim();

        Cuenta cuenta = CUENTAS.get(numeroCuenta);
        if (cuenta == null || !cuenta.validarPin(pin)) {
            System.out.println("Cuenta o PIN incorrectos. Sesion finalizada.");
            return;
        }

        System.out.println("Bienvenido, cuenta " + cuenta.getNumeroCuenta());
        menuPrincipal(cuenta);
    }

    private static void menuPrincipal(Cuenta cuenta) {
        int opcion;
        do {
            System.out.println("\n1. Consultar saldo");
            System.out.println("2. Retirar");
            System.out.println("3. Depositar");
            System.out.println("4. Ver historial de transacciones");
            System.out.println("5. Cambiar PIN");
            System.out.println("0. Salir");
            opcion = leerEntero("Seleccione una opcion: ");

            try {
                switch (opcion) {
                    case 1 -> System.out.printf("Saldo actual: %.2f%n", cuenta.getSaldo());
                    case 2 -> {
                        double monto = leerDouble("Monto a retirar: ");
                        cuenta.retirar(monto);
                        System.out.println("Retiro exitoso. Nuevo saldo: " + cuenta.getSaldo());
                    }
                    case 3 -> {
                        double monto = leerDouble("Monto a depositar: ");
                        cuenta.depositar(monto);
                        System.out.println("Deposito exitoso. Nuevo saldo: " + cuenta.getSaldo());
                    }
                    case 4 -> cuenta.getHistorial().forEach(System.out::println);
                    case 5 -> {
                        System.out.print("Nuevo PIN: ");
                        cuenta.cambiarPin(TECLADO.nextLine().trim());
                        System.out.println("PIN actualizado.");
                    }
                    case 0 -> System.out.println("Gracias por usar el cajero.");
                    default -> System.out.println("Opcion invalida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!TECLADO.hasNextInt()) {
            System.out.print("Ingrese un numero valido: ");
            TECLADO.next();
        }
        int valor = TECLADO.nextInt();
        TECLADO.nextLine();
        return valor;
    }

    private static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!TECLADO.hasNextDouble()) {
            System.out.print("Ingrese un numero valido: ");
            TECLADO.next();
        }
        double valor = TECLADO.nextDouble();
        TECLADO.nextLine();
        return valor;
    }
}
