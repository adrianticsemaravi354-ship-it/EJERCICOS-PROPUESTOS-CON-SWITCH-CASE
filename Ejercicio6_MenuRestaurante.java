import java.util.Scanner;

public class Ejercicio6_MenuRestaurante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== RESTAURANTE ===");
        System.out.println("1. Desayuno");
        System.out.println("2. Almuerzo");
        System.out.println("3. Cena");
        System.out.print("Seleccione turno: ");
        int turno = sc.nextInt();

        switch (turno) {
            case 1:
                System.out.println("\n-- DESAYUNO --");
                System.out.println("1. Avena con leche   - S/ 5.00");
                System.out.println("2. Pan con mantequilla - S/ 3.00");
                System.out.println("3. Jugo de naranja   - S/ 4.00");
                System.out.print("Seleccione plato: ");
                int platoD = sc.nextInt();
                switch (platoD) {
                    case 1: System.out.println("Avena con leche - S/ 5.00"); break;
                    case 2: System.out.println("Pan con mantequilla - S/ 3.00"); break;
                    case 3: System.out.println("Jugo de naranja - S/ 4.00"); break;
                    default: System.out.println("Plato inválido.");
                }
                break;

            case 2:
                System.out.println("\n-- ALMUERZO --");
                System.out.println("1. Arroz con pollo   - S/ 12.00");
                System.out.println("2. Lomo saltado      - S/ 15.00");
                System.out.println("3. Sopa de res       - S/ 10.00");
                System.out.print("Seleccione plato: ");
                int platoA = sc.nextInt();
                switch (platoA) {
                    case 1: System.out.println("Arroz con pollo - S/ 12.00"); break;
                    case 2: System.out.println("Lomo saltado - S/ 15.00"); break;
                    case 3: System.out.println("Sopa de res - S/ 10.00"); break;
                    default: System.out.println("Plato inválido.");
                }
                break;

            case 3:
                System.out.println("\n-- CENA --");
                System.out.println("1. Pollo a la brasa  - S/ 20.00");
                System.out.println("2. Pizza personal    - S/ 18.00");
                System.out.println("3. Ensalada mixta    - S/ 8.00");
                System.out.print("Seleccione plato: ");
                int platoC = sc.nextInt();
                switch (platoC) {
                    case 1: System.out.println("Pollo a la brasa - S/ 20.00"); break;
                    case 2: System.out.println("Pizza personal - S/ 18.00"); break;
                    case 3: System.out.println("Ensalada mixta - S/ 8.00"); break;
                    default: System.out.println("Plato inválido.");
                }
                break;

            default:
                System.out.println("Turno inválido.");
        }

        sc.close();
    }
}
