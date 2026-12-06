import java.util.Scanner;
public class Ejercicio_653 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para administrar el menu del control electrico.
        //2. Solicitar cantidad de medidores y registrar grupos de 5 lecturas con ciclos Para anidados.
        //3. Validar con Mientras que el consumo este entre 1 y 1000 kWh.
        //4. Clasificar el consumo con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar parciales por medidor, informe energetico final, comparacion y reinicio.

        int datos_cargados = 0;
        int cant_medidores = 0;
        int tot_lecturas = 0;
        int val_lecturas = 0;
        int rech_lecturas = 0;
        float suma_kwh = 0;
        float kwh_mayor = 0;
        float kwh_menor = 1001;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 1001;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_extremo = 0;
        int c_alto_mod = 0;
        int c_norm_min = 0;
        int opcion;

        do {
            System.out.println("=== MENU CONTROL DE CONSUMO ELECTRICO ===");
            System.out.println("1. Registrar medidores y lecturas");
            System.out.println("2. Consultar informe energetico general");
            System.out.println("3. Consultar comparacion entre medidores");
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
                    tot_lecturas = 0;
                    val_lecturas = 0;
                    rech_lecturas = 0;
                    suma_kwh = 0;
                    kwh_mayor = 0;
                    kwh_menor = 1001;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 1001;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_extremo = 0;
                    c_alto_mod = 0;
                    c_norm_min = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de medidores (minimo 1):");
                    cant_medidores = sc.nextInt();
                    while (cant_medidores <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_medidores = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_medidores; i++) {
                        float kwh_med = 0;
                        float mayor_grupo = 0;
                        float menor_grupo = 1001;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- MEDIDOR " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese consumo lectura " + j + " (1 a 1000 kWh):");
                            float consumo = sc.nextFloat();
                            tot_lecturas = tot_lecturas + 1;

                            while ((consumo < 1) || (consumo > 1000)) {
                                rech_lecturas = rech_lecturas + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Lectura erronea. Ingrese entre 1 y 1000 kWh:");
                                consumo = sc.nextFloat();
                                tot_lecturas = tot_lecturas + 1;
                            }

                            val_lecturas = val_lecturas + 1;
                            kwh_med = kwh_med + consumo;
                            suma_kwh = suma_kwh + consumo;

                            if (consumo > kwh_mayor) {
                                kwh_mayor = consumo;
                                grupo_mayor = i;
                            }
                            if (consumo < kwh_menor) {
                                kwh_menor = consumo;
                                grupo_menor = i;
                            }
                            if (consumo > mayor_grupo) {
                                mayor_grupo = consumo;
                            }
                            if (consumo < menor_grupo) {
                                menor_grupo = consumo;
                            }

                            if (consumo >= 900) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("AVISO: Pico de sobreconsumo detectado!");
                            }

                            String tarifa;
                            if (consumo <= 300) {
                                tarifa = "Tarifa Subsidiada";
                            } else {
                                tarifa = "Tarifa Comercial";
                            }

                            int rango_kwh = (int) (consumo / 200);
                            String nivel_cons;
                            switch (rango_kwh) {
                                case 5:
                                case 4:
                                    nivel_cons = "Consumo Extremo";
                                    c_extremo = c_extremo + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_alto_mod = c_alto_mod + 1;
                                    if ((consumo >= 500) && (i == 1)) {
                                        nivel_cons = "Consumo Alto (Sector Industrial)";
                                    } else {
                                        if (consumo >= 500) {
                                            nivel_cons = "Consumo Alto";
                                        } else {
                                            nivel_cons = "Consumo Moderado";
                                        }
                                    }
                                    break;
                                default:
                                    c_norm_min = c_norm_min + 1;
                                    if (consumo >= 100) {
                                        nivel_cons = "Consumo Normal";
                                    } else {
                                        nivel_cons = "Consumo Minimo";
                                    }
                                    break;
                            }
                            System.out.println("Tarifa: " + tarifa + " | Nivel: " + nivel_cons);
                        }

                        float prom_med = kwh_med / 5;
                        if (prom_med > mejor_prom) {
                            mejor_prom = prom_med;
                            mejor_grupo = i;
                        }
                        if (prom_med < peor_prom) {
                            peor_prom = prom_med;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL MEDIDOR " + i + " ===");
                        System.out.println("Total kWh: " + kwh_med + " | Promedio: " + prom_med + " kWh");
                        System.out.println("Mayor lectura: " + mayor_grupo + " kWh | Menor lectura: " + menor_grupo + " kWh");
                        System.out.println("Picos sobreconsumo: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer medidor evaluado.");
                        } else {
                            if (prom_med > prom_anterior) {
                                System.out.println("Comparacion: Mayor consumo promedio que el medidor anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual consumo que el medidor anterior.");
                            }
                        }
                        prom_anterior = prom_med;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (val_lecturas == 0)) {
                        System.out.println("No existen lecturas registradas. Use la opcion 1.");
                    } else {
                        float prom_gral = suma_kwh / val_lecturas;
                        float porc_val = (val_lecturas * 100) / tot_lecturas;
                        float porc_rech = (rech_lecturas * 100) / tot_lecturas;
                        float porc_ext = (c_extremo * 100) / val_lecturas;

                        String clasif_final;
                        if (prom_gral >= 650) {
                            clasif_final = "Zona de Alta Demanda Energetica";
                        } else {
                            if (prom_gral >= 300) {
                                clasif_final = "Zona de Demanda Estandar";
                            } else {
                                clasif_final = "Zona de Bajo Consumo";
                            }
                        }

                        System.out.println("=== INFORME DE CONSUMO ELECTRICO ===");
                        System.out.println("Total procesado: " + tot_lecturas);
                        System.out.println("Validos: " + val_lecturas + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + rech_lecturas + " (" + porc_rech + "%)");
                        System.out.println("Energia total consumida: " + suma_kwh + " kWh");
                        System.out.println("Promedio general: " + prom_gral + " kWh");
                        System.out.println("Mayor consumo: " + kwh_mayor + " kWh (Medidor " + grupo_mayor + ")");
                        System.out.println("Menor consumo: " + kwh_menor + " kWh (Medidor " + grupo_menor + ")");
                        System.out.println("Picos de sobreconsumo (>=900 kWh): " + total_especiales);
                        System.out.println("Distribucion -> Extremo: " + c_extremo + " (" + porc_ext + "%) | Alto/Moderado: " + c_alto_mod + " | Normal/Minimo: " + c_norm_min);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen medidores registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE MEDIDORES ===");
                        System.out.println("Medidores evaluados: " + cant_medidores);
                        System.out.println("Mayor consumo promedio: Medidor " + mejor_grupo + " (" + mejor_prom + " kWh)");
                        System.out.println("Menor consumo promedio: Medidor " + peor_grupo + " (" + peor_prom + " kWh)");
                        System.out.println("Diferencia energetica: " + diferencia + " kWh");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_medidores = 0;
                    tot_lecturas = 0;
                    val_lecturas = 0;
                    rech_lecturas = 0;
                    suma_kwh = 0;
                    System.out.println("Lecturas electricas reiniciadas correctamente.");
                    break;

                case 5:
                    System.out.println("Finalizando sistema de control electrico...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}