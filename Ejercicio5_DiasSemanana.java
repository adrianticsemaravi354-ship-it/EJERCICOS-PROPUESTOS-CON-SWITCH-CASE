import java.util.Scanner;

public class Ejercicio5_DiasSemanana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número del 1 al 7: ");
        int dia = sc.nextInt();

        switch (dia) {
            case 1:
                System.out.println("Lunes - Laborable");
                break;

            case 2:
                System.out.println("Martes - Laborable");
                break;

            case 3:
                System.out.println("Miércoles - Laborable");
                break;

            case 4:
                System.out.println("Jueves - Laborable");
                break;

            case 5:
                System.out.println("Viernes - Laborable");
                break;

            case 6:
                System.out.println("Sábado - Fin de semana");
                break;

            case 7:
                System.out.println("Domingo - Fin de semana");
                break;

            default:
                System.out.println("Número inválido. Ingrese entre 1 y 7.");
        }

        sc.close();
    }
}