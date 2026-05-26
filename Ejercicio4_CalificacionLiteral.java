import java.util.Scanner;

public class Ejercicio4_CalificacionLiteral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la calificación (A, B, C, D, F): ");
        char nota = sc.next().toUpperCase().charAt(0);

        switch (nota) {
            case 'A':
                System.out.println("Excelente");
                break;

            case 'B':
                System.out.println("Bueno");
                break;

            case 'C':
                System.out.println("Regular");
                break;

            case 'D':
                System.out.println("Deficiente");
                break;

            case 'F':
                System.out.println("Reprobado");
                break;

            default:
                System.out.println("Calificación inválida.");
        }

        sc.close();
    }
}
