
import java.util.Scanner;

public class APE10 {
    public static void main(String[] arg) {

        Scanner sc = new Scanner(System.in);

        final float COFFEE = 1.50f;
        final float SANDWICH = 2.50f;
        final float JUGO_NATURAL = 2.00f;

        int ventas;
        float cuenta;
        String nombre;
        int opcion;
        int cant_productos;
        float total_ventas = 0;
        int i;

        System.out.println("Ingrese la cantidad de clientes:");
        ventas = sc.nextInt();
        sc.nextLine();

        for (i = 1; i <= ventas; i++) {

            System.out.println("\nCLIENTE " + i);

            System.out.println("Ingrese el nombre del cliente:");
            nombre = sc.nextLine();

            System.out.println("------------- MENU DEL DIA --------------");
            System.out.println("1. Cafe - $1.50");
            System.out.println("2. Sandwich - $2.50");
            System.out.println("3. Jugo natural - $2.00");

            System.out.println("Elige una opcion:");
            opcion = sc.nextInt();

            while ((opcion < 1) || (opcion > 3)) {
                System.out.println("Invalido. Ingrese una opcion entre 1 y 3:");
                opcion = sc.nextInt();
            }

            System.out.println("Ingrese la cantidad de productos:");
            cant_productos = sc.nextInt();

            switch (opcion) {

                case 1:
                    cuenta = COFFEE * cant_productos;
                    break;

                case 2:
                    cuenta = SANDWICH * cant_productos;
                    break;

                default:
                    cuenta = JUGO_NATURAL * cant_productos;
                    break;
            }

            System.out.println("Cliente: " + nombre);
            System.out.println("Valor a pagar: $" + cuenta);

            total_ventas = total_ventas + cuenta;

            sc.nextLine();
        }

        System.out.println("\n========== VENTAS DEL DIA ==========");
        System.out.println("Total recaudado: $" + total_ventas);

        sc.close();
    }
}

