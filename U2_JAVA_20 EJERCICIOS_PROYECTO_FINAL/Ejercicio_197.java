import java.util.Scanner;
public class Ejercicio_197 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para controlar si se repite la ejecucion del sistema de ventas.
        //2. Leer la cantidad de vendedores y registrar grupos de 5 ventas por vendedor.
        //3. Validar con Mientras que cada venta este entre 100 y 5000 dolares.
        //4. Clasificar ventas mediante Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Generar los parciales por vendedor y el reporte comercial final.

        String seguir;
        do {
            int total_reg = 0;
            int validos = 0;
            int rechazados = 0;
            float suma_ventas = 0;
            float venta_mayor = 0;
            float venta_menor = 5001;

            System.out.println("Ingrese cantidad de vendedores:");
            int cant_vendedores = sc.nextInt();

            for (int i = 1; i <= cant_vendedores; i++) {
                float ventas_vend = 0;
                System.out.println("--- VENDEDOR " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese total vendido " + j + " (100 a 5000):");
                    float venta = sc.nextFloat();
                    total_reg = total_reg + 1;

                    while ((venta < 100) || (venta > 5000)) {
                        rechazados = rechazados + 1;
                        System.out.println("Monto invalido. Ingrese venta entre 100 y 5000:");
                        venta = sc.nextFloat();
                        total_reg = total_reg + 1;
                    }

                    validos = validos + 1;
                    ventas_vend = ventas_vend + venta;
                    suma_ventas = suma_ventas + venta;

                    if (venta > venta_mayor) {
                        venta_mayor = venta;
                    }
                    if (venta < venta_menor) {
                        venta_menor = venta;
                    }

                    //Condicion simple
                    if (venta >= 4500) {
                        System.out.println("Bono extra por venta alta!");
                    }

                    //Condicion doble
                    String meta;
                    if (venta >= 1000) {
                        meta = "Meta Cumplida";
                    } else {
                        meta = "Bajo Meta";
                    }

                    //Condicion multiple con anidadas
                    int bloque = (int) (venta / 1000);
                    String cat_venta;
                    switch (bloque) {
                        case 5:
                        case 4:
                            cat_venta = "Venta Estrella";
                            break;
                        case 3:
                        case 2:
                            if (venta >= 2500) {
                                cat_venta = "Venta Alta";
                            } else {
                                cat_venta = "Venta Media";
                            }
                            break;
                        default:
                            if (venta >= 500) {
                                cat_venta = "Venta Regular";
                            } else {
                                cat_venta = "Venta Minima";
                            }
                            break;
                    }
                    System.out.println("Estado: " + meta + " | Categoria: " + cat_venta);
                }

                float prom_vend = ventas_vend / 5;
                System.out.println("Total vendedor " + i + ": $" + ventas_vend + " | Promedio: $" + prom_vend);
            }

            float prom_ventas;
            if (validos > 0) {
                prom_ventas = suma_ventas / validos;
            } else {
                prom_ventas = 0;
            }

            String clasif_final;
            if (prom_ventas >= 3000) {
                clasif_final = "Equipo Comercial Alto Rendimiento";
            } else {
                if (prom_ventas >= 1500) {
                    clasif_final = "Equipo Comercial Estable";
                } else {
                    clasif_final = "Requiere Estrategia de Ventas";
                }
            }

            System.out.println("=== REPORTE COMERCIAL FINAL ===");
            System.out.println("Total procesado: " + total_reg);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio de ventas: $" + prom_ventas);
            System.out.println("Mayor venta: $" + venta_mayor);
            System.out.println("Menor venta: $" + venta_menor);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea realizar otro control de ventas? (S/N):");
            seguir = sc.next();
        } while (seguir.equals("S") || seguir.equals("s"));
        sc.close();
    }
}
