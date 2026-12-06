import java.util.Scanner;
public class Ejercicio_205 {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para permitir repetir la evaluacion del torneo.
        //2. Leer cantidad de participantes y procesar grupos de 5 registros de puntuacion.
        //3. Validar con Mientras que la puntuacion este entre 0 y 500 puntos.
        //4. Clasificar desempeno con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar parciales por participante y el informe final del torneo.

        String repetir;
        do {
            int tot_proc = 0;
            int validos = 0;
            int rechazados = 0;
            float suma_puntos = 0;
            float pts_mayor = -1;
            float pts_menor = 501;

            System.out.println("Ingrese cantidad de participantes:");
            int cant_participantes = sc.nextInt();

            for (int i = 1; i <= cant_participantes; i++) {
                float pts_part = 0;
                System.out.println("--- PARTICIPANTE " + i + " ---");

                //Grupo de 5 registros segun enunciado
                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese puntuacion prueba " + j + " (0 a 500):");
                    float puntos = sc.nextFloat();
                    tot_proc = tot_proc + 1;

                    while ((puntos < 0) || (puntos > 500)) {
                        rechazados = rechazados + 1;
                        System.out.println("Puntuacion fuera de rango. Ingrese entre 0 y 500:");
                        puntos = sc.nextFloat();
                        tot_proc = tot_proc + 1;
                    }

                    validos = validos + 1;
                    pts_part = pts_part + puntos;
                    suma_puntos = suma_puntos + puntos;

                    if (puntos > pts_mayor) {
                        pts_mayor = puntos;
                    }
                    if (puntos < pts_menor) {
                        pts_menor = puntos;
                    }

                    //Condicion simple
                    if (puntos == 500) {
                        System.out.println("Puntuacion maxima perfecta!");
                    }

                    //Condicion doble
                    String estado_p;
                    if (puntos >= 250) {
                        estado_p = "Clasificado";
                    } else {
                        estado_p = "Eliminado";
                    }

                    //Condicion multiple y anidada
                    int rango_pts = (int) (puntos / 100);
                    String medalla;
                    switch (rango_pts) {
                        case 5:
                        case 4:
                            medalla = "Nivel Oro";
                            break;
                        case 3:
                        case 2:
                            if (puntos >= 300) {
                                medalla = "Nivel Plata";
                            } else {
                                medalla = "Nivel Bronce";
                            }
                            break;
                        default:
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
                System.out.println("Total participante " + i + ": " + pts_part + " pts | Promedio: " + prom_part);
            }

            float prom_gral;
            if (validos > 0) {
                prom_gral = suma_puntos / validos;
            } else {
                prom_gral = 0;
            }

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
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio general: " + prom_gral + " puntos");
            System.out.println("Mayor puntuacion: " + pts_mayor);
            System.out.println("Menor puntuacion: " + pts_menor);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea evaluar otro torneo? (S/N):");
            repetir = sc.next();
        } while (repetir.equals("S") || repetir.equals("s"));
        sc.close();
    } 
}
