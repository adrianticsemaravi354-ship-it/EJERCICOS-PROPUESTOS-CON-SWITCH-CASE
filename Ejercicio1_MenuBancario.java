import java.util.Scanner;

public class Ejercicio1_MenuBancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 1000.0;
        int opcion;

        do {
            System.out.println("\n=== MENÚ BANCARIO ===");
            System.out.println("Saldo actual: S/ " + saldo);
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Monto a depositar: S/ ");
                    double deposito = sc.nextDouble();
                    if (deposito <= 0) {
                        System.out.println("Error: el monto debe ser mayor a 0.");
                    } else {
                        saldo += deposito;
                        System.out.println("Depósito exitoso. Nuevo saldo: S/ " + saldo);
                    }
                    break;

                case 2:
                    System.out.print("Monto a retirar: S/ ");
                    double retiro = sc.nextDouble();
                    if (retiro <= 0) {
                        System.out.println("Error: el monto debe ser mayor a 0.");
                    } else if (retiro > saldo) {
                        System.out.println("Error: saldo insuficiente.");
                    } else {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso. Nuevo saldo: S/ " + saldo);
                    }
                    break;

                case 3:
                    System.out.println("Saldo disponible: S/ " + saldo);
                    break;

                case 4:
                    System.out.println("Saliendo... ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 4);

        sc.close();
    }
}
