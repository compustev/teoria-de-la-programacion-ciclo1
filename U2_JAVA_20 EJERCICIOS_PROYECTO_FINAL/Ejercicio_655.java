import java.util.Scanner;
public class Ejercicio_655 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para controlar el menu interactivo del torneo deportivo.
        //2. Leer cantidad de participantes y procesar grupos de 5 puntuaciones con ciclos Para anidados.
        //3. Validar con Mientras que la puntuacion este entre 0 y 500 puntos.
        //4. Clasificar desempeno con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar parciales por participante, informe final del torneo, comparacion y reinicio.

        int datos_cargados = 0;
        int cant_participantes = 0;
        int tot_proc = 0;
        int validos = 0;
        int rechazados = 0;
        float suma_puntos = 0;
        float pts_mayor = -1;
        float pts_menor = 501;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 501;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_oro = 0;
        int c_pla_bro = 0;
        int c_hon_sin = 0;
        int opcion;

        do {
            System.out.println("=== MENU TORNEOS DEPORTIVOS ===");
            System.out.println("1. Registrar participantes y puntuaciones");
            System.out.println("2. Consultar informe general del torneo");
            System.out.println("3. Consultar comparacion entre participantes");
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
                    tot_proc = 0;
                    validos = 0;
                    rechazados = 0;
                    suma_puntos = 0;
                    pts_mayor = -1;
                    pts_menor = 501;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 501;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_oro = 0;
                    c_pla_bro = 0;
                    c_hon_sin = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de participantes (minimo 1):");
                    cant_participantes = sc.nextInt();
                    while (cant_participantes <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_participantes = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_participantes; i++) {
                        float pts_part = 0;
                        float mayor_grupo = -1;
                        float menor_grupo = 501;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- PARTICIPANTE " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese puntuacion prueba " + j + " (0 a 500):");
                            float puntos = sc.nextFloat();
                            tot_proc = tot_proc + 1;

                            while ((puntos < 0) || (puntos > 500)) {
                                rechazados = rechazados + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Puntuacion fuera de rango. Ingrese entre 0 y 500:");
                                puntos = sc.nextFloat();
                                tot_proc = tot_proc + 1;
                            }

                            validos = validos + 1;
                            pts_part = pts_part + puntos;
                            suma_puntos = suma_puntos + puntos;

                            if (puntos > pts_mayor) {
                                pts_mayor = puntos;
                                grupo_mayor = i;
                            }
                            if (puntos < pts_menor) {
                                pts_menor = puntos;
                                grupo_menor = i;
                            }
                            if (puntos > mayor_grupo) {
                                mayor_grupo = puntos;
                            }
                            if (puntos < menor_grupo) {
                                menor_grupo = puntos;
                            }

                            if (puntos == 500) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("Puntuacion maxima perfecta!");
                            }

                            String estado_p;
                            if (puntos >= 250) {
                                estado_p = "Clasificado";
                            } else {
                                estado_p = "Eliminado";
                            }

                            int rango_pts = (int) (puntos / 100);
                            String medalla;
                            switch (rango_pts) {
                                case 5:
                                case 4:
                                    medalla = "Nivel Oro";
                                    c_oro = c_oro + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_pla_bro = c_pla_bro + 1;
                                    if ((puntos >= 300) && (i == 1)) {
                                        medalla = "Nivel Plata (Cabeza de Serie)";
                                    } else {
                                        if (puntos >= 300) {
                                            medalla = "Nivel Plata";
                                        } else {
                                            medalla = "Nivel Bronce";
                                        }
                                    }
                                    break;
                                default:
                                    c_hon_sin = c_hon_sin + 1;
                                    if (puntos >= 100) {
                                        medalla = "Mencion Honorifica";
                                    } else {
                                        medalla = "Sin Clasificacion";
                                    }
                                    break;
                            }
                            System.out.println("Estado: " + estado_p + " | Rango: " + medalla);
                        }

                        float prom_part = pts_part / 5;
                        if (prom_part > mejor_prom) {
                            mejor_prom = prom_part;
                            mejor_grupo = i;
                        }
                        if (prom_part < peor_prom) {
                            peor_prom = prom_part;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL PARTICIPANTE " + i + " ===");
                        System.out.println("Total puntos: " + pts_part + " | Promedio: " + prom_part);
                        System.out.println("Mayor marca: " + mayor_grupo + " | Menor marca: " + menor_grupo);
                        System.out.println("Marcas perfectas (500): " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer participante evaluado.");
                        } else {
                            if (prom_part > prom_anterior) {
                                System.out.println("Comparacion: Supero el promedio del participante anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual al participante anterior.");
                            }
                        }
                        prom_anterior = prom_part;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (validos == 0)) {
                        System.out.println("No existen puntuaciones registradas. Use la opcion 1.");
                    } else {
                        float prom_gral = suma_puntos / validos;
                        float porc_val = (validos * 100) / tot_proc;
                        float porc_rech = (rechazados * 100) / tot_proc;
                        float porc_oro = (c_oro * 100) / validos;

                        String clasif_final;
                        if (prom_gral >= 350) {
                            clasif_final = "Torneo de Nivel Elite";
                        } else {
                            if (prom_gral >= 200) {
                                clasif_final = "Torneo Competitivo";
                            } else {
                                clasif_final = "Torneo Formativo";
                            }
                        }

                        System.out.println("=== INFORME FINAL DEL TORNEO DEPORTIVO ===");
                        System.out.println("Total procesado: " + tot_proc);
                        System.out.println("Validos: " + validos + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + rechazados + " (" + porc_rech + "%)");
                        System.out.println("Puntos totales acumulados: " + suma_puntos);
                        System.out.println("Promedio general: " + prom_gral + " puntos");
                        System.out.println("Mayor puntuacion: " + pts_mayor + " (Participante " + grupo_mayor + ")");
                        System.out.println("Menor puntuacion: " + pts_menor + " (Participante " + grupo_menor + ")");
                        System.out.println("Puntuaciones perfectas (500): " + total_especiales);
                        System.out.println("Distribucion -> Oro: " + c_oro + " (" + porc_oro + "%) | Plata/Bronce: " + c_pla_bro + " | Mencion/Sin: " + c_hon_sin);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen participantes registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE PARTICIPANTES ===");
                        System.out.println("Participantes evaluados: " + cant_participantes);
                        System.out.println("Lider del torneo: Participante " + mejor_grupo + " (promedio " + mejor_prom + " pts)");
                        System.out.println("Menor puntaje promedio: Participante " + peor_grupo + " (promedio " + peor_prom + " pts)");
                        System.out.println("Brecha de puntuacion: " + diferencia + " puntos");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_participantes = 0;
                    tot_proc = 0;
                    validos = 0;
                    rechazados = 0;
                    suma_puntos = 0;
                    System.out.println("Resultados del torneo reiniciados correctamente.");
                    break;

                case 5:
                    System.out.println("Cerrando sistema de torneos deportivos...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}