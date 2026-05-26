import java.util.Scanner;

public class Ejercicio2_ConversorUnidades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CONVERSOR DE UNIDADES ===");
        System.out.println("1. Metros a Kilómetros");
        System.out.println("2. Kilómetros a Metros");
        System.out.println("3. Celsius a Fahrenheit");
        System.out.println("4. Fahrenheit a Celsius");
        System.out.print("Opción: ");
        int opcion = sc.nextInt();

        System.out.print("Ingrese el valor: ");
        double valor = sc.nextDouble();
        double resultado;

        switch (opcion) {
            case 1:
                resultado = valor / 1000.0;
                System.out.println(valor + " m = " + resultado + " km");
                break;

            case 2:
                resultado = valor * 1000.0;
                System.out.println(valor + " km = " + resultado + " m");
                break;

            case 3:
                resultado = (valor * 9.0 / 5.0) + 32;
                System.out.println(valor + " °C = " + resultado + " °F");
                break;

            case 4:
                resultado = (valor - 32) * 5.0 / 9.0;
                System.out.println(valor + " °F = " + resultado + " °C");
                break;

            default:
                System.out.println("Opción inválida.");
        }

        sc.close();
    }
}
