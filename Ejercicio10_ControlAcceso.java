import java.util.Scanner;

public class Ejercicio10_ControlAcceso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese tipo de usuario (ADMIN, USER, GUEST): ");
        String rol = sc.next().toUpperCase();

        switch (rol) {
            case "ADMIN":
                System.out.println("Rol: ADMINISTRADOR");
                System.out.println("Permisos: Acceso total");
                System.out.println("  ✔ Crear usuarios");
                System.out.println("  ✔ Modificar registros");
                System.out.println("  ✔ Eliminar datos");
                System.out.println("  ✔ Ver reportes");
                break;

            case "USER":
                System.out.println("Rol: USUARIO");
                System.out.println("Permisos: Acceso parcial");
                System.out.println("  ✔ Modificar sus datos");
                System.out.println("  ✔ Ver reportes propios");
                System.out.println("  ✘ No puede eliminar datos");
                System.out.println("  ✘ No puede gestionar usuarios");
                break;

            case "GUEST":
                System.out.println("Rol: INVITADO");
                System.out.println("Permisos: Solo lectura");
                System.out.println("  ✔ Ver contenido público");
                System.out.println("  ✘ No puede modificar nada");
                System.out.println("  ✘ No puede acceder a datos privados");
                break;

            default:
                System.out.println("Rol inválido. Use ADMIN, USER o GUEST.");
        }

        sc.close();
    }
}
