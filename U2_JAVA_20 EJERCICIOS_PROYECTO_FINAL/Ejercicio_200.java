import java.util.Scanner;
public class Ejercicio_200 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para permitir repetir el turno de produccion.
        //2. Solicitar cantidad de operarios y capturar grupos de 5 registros de produccion.
        //3. Validar con Mientras que las unidades esten entre 10 y 2000.
        //4. Clasificar cada lote con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Calcular parciales por operario y mostrar el reporte industrial final.

        String op;
        do {
            int total_proc = 0;
            int validos = 0;
            int rechazados = 0;
            float suma_prod = 0;
            float prod_mayor = 0;
            float prod_menor = 2001;

            System.out.println("Ingrese cantidad de operarios:");
            int cant_operarios = sc.nextInt();

            for (int i = 1; i <= cant_operarios; i++) {
                float suma_op = 0;
                System.out.println("--- OPERARIO " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese produccion lote " + j + " (10 a 2000):");
                    float prod = sc.nextFloat();
                    total_proc = total_proc + 1;

                    while ((prod < 10) || (prod > 2000)) {
                        rechazados = rechazados + 1;
                        System.out.println("Dato fuera de rango. Ingrese entre 10 y 2000:");
                        prod = sc.nextFloat();
                        total_proc = total_proc + 1;
                    }

                    validos = validos + 1;
                    suma_op = suma_op + prod;
                    suma_prod = suma_prod + prod;

                    if (prod > prod_mayor) {
                        prod_mayor = prod;
                    }
                    if (prod < prod_menor) {
                        prod_menor = prod;
                    }

                    //Condicion simple
                    if (prod >= 1800) {
                        System.out.println("Record de produccion en este lote!");
                    }

                    //Condicion doble
                    String cumplimiento;
                    if (prod >= 500) {
                        cumplimiento = "Turno Eficiente";
                    } else {
                        cumplimiento = "Turno Lento";
                    }

                    //Condicion multiple y anidada
                    int nivel_p = (int) (prod / 400);
                    String rend;
                    switch (nivel_p) {
                        case 5:
                        case 4:
                            rend = "Produccion Maxima";
                            break;
                        case 3:
                        case 2:
                            if (prod >= 1000) {
                                rend = "Produccion Alta";
                            } else {
                                rend = "Produccion Media";
                            }
                            break;
                        default:
                            if (prod >= 200) {
                                rend = "Produccion Regular";
                            } else {
                                rend = "Produccion Minima";
                            }
                            break;
                    }
                    System.out.println("Estado: " + cumplimiento + " | Nivel: " + rend);
                }

                float prom_op = suma_op / 5;
                System.out.println("Total operario " + i + ": " + suma_op + " uds | Promedio: " + prom_op);
            }

            float prom_gral;
            if (validos > 0) {
                prom_gral = suma_prod / validos;
            } else {
                prom_gral = 0;
            }

            String clasif_final;
            if (prom_gral >= 1200) {
                clasif_final = "Planta en Optima Capacidad";
            } else {
                if (prom_gral >= 600) {
                    clasif_final = "Planta en Capacidad Normal";
                } else {
                    clasif_final = "Planta con Baja Productividad";
                }
            }

            System.out.println("=== REPORTE DE PRODUCCION INDUSTRIAL ===");
            System.out.println("Total procesado: " + total_proc);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio general: " + prom_gral + " unidades");
            System.out.println("Mayor produccion: " + prod_mayor);
            System.out.println("Menor produccion: " + prod_menor);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea evaluar otro turno? (S/N):");
            op = sc.next();
        } while (op.equals("S") || op.equals("s"));
        sc.close();
    }
}
