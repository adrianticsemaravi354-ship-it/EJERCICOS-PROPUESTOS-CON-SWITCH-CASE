import java.util.Scanner;

public class Ejercicio8_OperacionesLogicas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Operador (AND, OR, XOR): ");
        String operador = sc.next().toUpperCase();

        System.out.print("Primer valor booleano (true/false): ");
        boolean a = sc.nextBoolean();

        System.out.print("Segundo valor booleano (true/false): ");
        boolean b = sc.nextBoolean();

        boolean resultado;

        switch (operador) {
            case "AND":
                resultado = a && b;
                System.out.println(a + " AND " + b + " = " + resultado);
                break;

            case "OR":
                resultado = a || b;
                System.out.println(a + " OR " + b + " = " + resultado);
                break;

            case "XOR":
                resultado = a ^ b;
                System.out.println(a + " XOR " + b + " = " + resultado);
                break;

            default:
                System.out.println("Operador inválido. Use AND, OR o XOR.");
        }

        sc.close();
    }
}
