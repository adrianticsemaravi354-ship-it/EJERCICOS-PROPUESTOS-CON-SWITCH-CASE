import java.util.Scanner;

public class Ejercicio3_CalculadoraAvanzada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULADORA AVANZADA ===");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Potencia");
        System.out.print("Opción: ");

        if (!sc.hasNextInt()) {
            System.out.println("Error: entrada inválida.");
            sc.close();
            return;
        }

        int opcion = sc.nextInt();

        System.out.print("Primer número: ");
        double a = sc.nextDouble();

        System.out.print("Segundo número: ");
        double b = sc.nextDouble();

        switch (opcion) {
            case 1:
                System.out.println("Resultado: " + (a + b));
                break;

            case 2:
                System.out.println("Resultado: " + (a - b));
                break;

            case 3:
                System.out.println("Resultado: " + (a * b));
                break;

            case 4:
                if (b == 0) {
                    System.out.println("Error: no se puede dividir entre cero.");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
                break;

            case 5:
                System.out.println("Resultado: " + Math.pow(a, b));
                break;

            default:
                System.out.println("Opción inválida.");
        }

        sc.close();
    }
}
