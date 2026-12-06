import java.util.Scanner;
public class Ejercicio_650 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para controlar el menu interactivo de produccion industrial.
        //2. Solicitar cantidad de operarios y capturar grupos de 5 lotes con ciclos Para anidados.
        //3. Validar con Mientras que las unidades esten entre 10 y 2000.
        //4. Clasificar cada lote con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar parciales por operario, informe industrial general, comparacion y reinicio.

        int datos_cargados = 0;
        int cant_operarios = 0;
        int total_proc = 0;
        int validos = 0;
        int rechazados = 0;
        float suma_prod = 0;
        float prod_mayor = 0;
        float prod_menor = 2001;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 2001;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_maxima = 0;
        int c_alta_media = 0;
        int c_reg_min = 0;
        int opcion;

        do {
            System.out.println("=== MENU PRODUCCION INDUSTRIAL ===");
            System.out.println("1. Registrar operarios y lotes");
            System.out.println("2. Consultar informe industrial general");
            System.out.println("3. Consultar comparacion entre operarios");
            System.out.println("4. Reiniciar datos");
            System.out.println("5. Salir");
            System.out.println("Seleccione una opcion (1 a 5):");
            opcion = sc.nextInt();

            while ((opcion < 1) || (opcion > 5)) {
                System.out.println("Opcion invalida. Ingrese entre 1 y 5:");
                opcion = sc.nextInt();
            }

            switch (opcion) {
                case 1:
                    total_proc = 0;
                    validos = 0;
                    rechazados = 0;
                    suma_prod = 0;
                    prod_mayor = 0;
                    prod_menor = 2001;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 2001;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_maxima = 0;
                    c_alta_media = 0;
                    c_reg_min = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de operarios (minimo 1):");
                    cant_operarios = sc.nextInt();
                    while (cant_operarios <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_operarios = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_operarios; i++) {
                        float suma_op = 0;
                        float mayor_grupo = 0;
                        float menor_grupo = 2001;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- OPERARIO " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese produccion lote " + j + " (10 a 2000):");
                            float prod = sc.nextFloat();
                            total_proc = total_proc + 1;

                            while ((prod < 10) || (prod > 2000)) {
                                rechazados = rechazados + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Dato fuera de rango. Ingrese entre 10 y 2000:");
                                prod = sc.nextFloat();
                                total_proc = total_proc + 1;
                            }

                            validos = validos + 1;
                            suma_op = suma_op + prod;
                            suma_prod = suma_prod + prod;

                            if (prod > prod_mayor) {
                                prod_mayor = prod;
                                grupo_mayor = i;
                            }
                            if (prod < prod_menor) {
                                prod_menor = prod;
                                grupo_menor = i;
                            }
                            if (prod > mayor_grupo) {
                                mayor_grupo = prod;
                            }
                            if (prod < menor_grupo) {
                                menor_grupo = prod;
                            }

                            if (prod >= 1800) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("Record de produccion en este lote!");
                            }

                            String cumplimiento;
                            if (prod >= 500) {
                                cumplimiento = "Turno Eficiente";
                            } else {
                                cumplimiento = "Turno Lento";
                            }

                            int nivel_p = (int) (prod / 400);
                            String rend;
                            switch (nivel_p) {
                                case 5:
                                case 4:
                                    rend = "Produccion Maxima";
                                    c_maxima = c_maxima + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_alta_media = c_alta_media + 1;
                                    if ((prod >= 1000) && (i == 1)) {
                                        rend = "Produccion Alta (Linea Principal)";
                                    } else {
                                        if (prod >= 1000) {
                                            rend = "Produccion Alta";
                                        } else {
                                            rend = "Produccion Media";
                                        }
                                    }
                                    break;
                                default:
                                    c_reg_min = c_reg_min + 1;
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
                        if (prom_op > mejor_prom) {
                            mejor_prom = prom_op;
                            mejor_grupo = i;
                        }
                        if (prom_op < peor_prom) {
                            peor_prom = prom_op;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL OPERARIO " + i + " ===");
                        System.out.println("Total fabricado: " + suma_op + " uds | Promedio: " + prom_op + " uds");
                        System.out.println("Mayor lote: " + mayor_grupo + " | Menor lote: " + menor_grupo);
                        System.out.println("Lotes record: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer operario registrado.");
                        } else {
                            if (prom_op > prom_anterior) {
                                System.out.println("Comparacion: Supero al operario anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual al operario anterior.");
                            }
                        }
                        prom_anterior = prom_op;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (validos == 0)) {
                        System.out.println("No existen lotes registrados. Use la opcion 1.");
                    } else {
                        float prom_gral = suma_prod / validos;
                        float porc_val = (validos * 100) / total_proc;
                        float porc_rech = (rechazados * 100) / total_proc;
                        float porc_max = (c_maxima * 100) / validos;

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
                        System.out.println("Validos: " + validos + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + rechazados + " (" + porc_rech + "%)");
                        System.out.println("Produccion total de planta: " + suma_prod + " unidades");
                        System.out.println("Promedio general: " + prom_gral + " unidades");
                        System.out.println("Mayor produccion: " + prod_mayor + " (Operario " + grupo_mayor + ")");
                        System.out.println("Menor produccion: " + prod_menor + " (Operario " + grupo_menor + ")");
                        System.out.println("Lotes record (>=1800): " + total_especiales);
                        System.out.println("Distribucion -> Maxima: " + c_maxima + " (" + porc_max + "%) | Alta/Media: " + c_alta_media + " | Regular/Minima: " + c_reg_min);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen operarios registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE OPERARIOS ===");
                        System.out.println("Operarios evaluados: " + cant_operarios);
                        System.out.println("Mejor operario: Operario " + mejor_grupo + " con promedio " + mejor_prom + " uds");
                        System.out.println("Menor operario: Operario " + peor_grupo + " con promedio " + peor_prom + " uds");
                        System.out.println("Diferencia productiva: " + diferencia + " unidades");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_operarios = 0;
                    total_proc = 0;
                    validos = 0;
                    rechazados = 0;
                    suma_prod = 0;
                    System.out.println("Datos de produccion reiniciados correctamente.");
                    break;

                case 5:
                    System.out.println("Cerrando sistema de produccion industrial...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}
