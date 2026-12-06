import java.util.Scanner;
public class Ejercicio_198 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Controlar repeticion general con Hacer-Mientras.
        //2. Leer cantidad de productos y procesar 5 registros de stock por producto.
        //3. Validar con Mientras que el stock este entre 0 y 1000 unidades.
        //4. Clasificar el stock usando Si simple, Si-Sino, Segun y condicionales anidados.
        //5. Mostrar subtotales por producto y el reporte general de inventario.

        String resp;
        do {
            int total_procesado = 0;
            int reg_validos = 0;
            int reg_rechazados = 0;
            float suma_stock = 0;
            float stock_mayor = -1;
            float stock_menor = 1001;

            System.out.println("Ingrese cantidad de productos a procesar:");
            int cant_productos = sc.nextInt();

            for (int i = 1; i <= cant_productos; i++) {
                float acum_prod = 0;
                System.out.println("--- PRODUCTO " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese stock " + j + " (0 a 1000):");
                    float stock = sc.nextFloat();
                    total_procesado = total_procesado + 1;

                    while ((stock < 0) || (stock > 1000)) {
                        reg_rechazados = reg_rechazados + 1;
                        System.out.println("Stock invalido. Ingrese valor entre 0 y 1000:");
                        stock = sc.nextFloat();
                        total_procesado = total_procesado + 1;
                    }

                    reg_validos = reg_validos + 1;
                    acum_prod = acum_prod + stock;
                    suma_stock = suma_stock + stock;

                    if (stock > stock_mayor) {
                        stock_mayor = stock;
                    }
                    if (stock < stock_menor) {
                        stock_menor = stock;
                    }

                    //Condicion simple
                    if (stock == 0) {
                        System.out.println("ALERTA: Producto agotado!");
                    }

                    //Condicion doble
                    String disp;
                    if (stock >= 100) {
                        disp = "Disponible";
                    } else {
                        disp = "Reabastecer";
                    }

                    //Condicion multiple y anidada
                    int nivel_inv = (int) (stock / 200);
                    String estado_bodega;
                    switch (nivel_inv) {
                        case 5:
                        case 4:
                            estado_bodega = "Sobrestock";
                            break;
                        case 3:
                        case 2:
                            if (stock >= 500) {
                                estado_bodega = "Inventario Optimo";
                            } else {
                                estado_bodega = "Inventario Normal";
                            }
                            break;
                        default:
                            if (stock >= 50) {
                                estado_bodega = "Stock Bajo";
                            } else {
                                estado_bodega = "Stock Critico";
                            }
                            break;
                    }
                    System.out.println("Condicion: " + disp + " | Estado: " + estado_bodega);
                }

                float prom_prod = acum_prod / 5;
                System.out.println("Promedio stock producto " + i + ": " + prom_prod + " unidades");
            }

            float prom_general;
            if (reg_validos > 0) {
                prom_general = suma_stock / reg_validos;
            } else {
                prom_general = 0;
            }

            String clasif_final;
            if (prom_general >= 600) {
                clasif_final = "Bodega Abastecida";
            } else {
                if (prom_general >= 250) {
                    clasif_final = "Abastecimiento Moderado";
                } else {
                    clasif_final = "Deficit de Inventario";
                }
            }

            System.out.println("=== INFORME DE INVENTARIO ===");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros validos: " + reg_validos);
            System.out.println("Registros rechazados: " + reg_rechazados);
            System.out.println("Promedio general de stock: " + prom_general);
            System.out.println("Mayor stock: " + stock_mayor);
            System.out.println("Menor stock: " + stock_menor);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea procesar otro inventario? (S/N):");
            resp = sc.next();
        } while (resp.equals("S") || resp.equals("s"));
        sc.close();
    }
}
