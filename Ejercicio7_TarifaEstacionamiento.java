import java.util.Scanner;

public class Ejercicio7_TarifaEstacionamiento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== ESTACIONAMIENTO ===");
        System.out.println("1. Moto");
        System.out.println("2. Auto");
        System.out.println("3. Camión");
        System.out.print("Tipo de vehículo: ");
        int tipo = sc.nextInt();

        System.out.print("Horas de estacionamiento: ");
        int horas = sc.nextInt();

        if (horas <= 0) {
            System.out.println("Error: las horas deben ser mayor a 0.");
            sc.close();
            return;
        }

        double tarifaBase;

        switch (tipo) {
            case 1:
                tarifaBase = 1.50;
                System.out.println("Vehículo: Moto");
                break;

            case 2:
                tarifaBase = 3.00;
                System.out.println("Vehículo: Auto");
                break;

            case 3:
                tarifaBase = 5.00;
                System.out.println("Vehículo: Camión");
                break;

            default:
                System.out.println("Tipo de vehículo inválido.");
                sc.close();
                return;
        }

        double total = tarifaBase * horas;
        System.out.println("Horas: " + horas);
        System.out.println("Tarifa por hora: S/ " + tarifaBase);
        System.out.println("Total a pagar:   S/ " + total);

        sc.close();
    }
}
