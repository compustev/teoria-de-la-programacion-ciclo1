import java.util.Scanner;
public class Ejercicio_196 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Iniciar el ciclo Hacer-Mientras para permitir repetir todo el proceso si el usuario desea.
        //2. Leer la cantidad de estudiantes y procesar grupos de 5 notas por cada uno.
        //3. Validar con Mientras que cada nota este entre 0 y 100, contando validos y rechazados.
        //4. Clasificar la nota con Si simple, Si-Sino doble, Segun multiple y condicionales anidados.
        //5. Calcular promedios, mayor, menor y mostrar reportes parciales y generales.

        String opcion;
        do {
            //Inicializacion de acumuladores y contadores generales
            int total_procesados = 0;
            int cant_validos = 0;
            int cant_rechazados = 0;
            float suma_general = 0;
            float mayor_nota = -1;
            float menor_nota = 101;

            System.out.println("Ingrese cantidad de estudiantes:");
            int cant_estudiantes = sc.nextInt();

            //Ciclo Para externo para cada estudiante
            for (int i = 1; i <= cant_estudiantes; i++) {
                float suma_est = 0;
                System.out.println("--- PROCESANDO ESTUDIANTE " + i + " ---");

                //Ciclo Para interno para el grupo de 5 registros
                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese nota " + j + " (0 a 100):");
                    float nota = sc.nextFloat();
                    total_procesados = total_procesados + 1;

                    //Validacion con Mientras
                    while ((nota < 0) || (nota > 100)) {
                        cant_rechazados = cant_rechazados + 1;
                        System.out.println("Error, nota fuera de rango. Ingrese nuevamente:");
                        nota = sc.nextFloat();
                        total_procesados = total_procesados + 1;
                    }

                    cant_validos = cant_validos + 1;
                    suma_est = suma_est + nota;
                    suma_general = suma_general + nota;

                    //Actualizar mayor y menor
                    if (nota > mayor_nota) {
                        mayor_nota = nota;
                    }
                    if (nota < menor_nota) {
                        menor_nota = nota;
                    }

                    //Condicion simple
                    if (nota == 100) {
                        System.out.println("Nota perfecta alcanzada.");
                    }

                    //Condicion doble
                    String estado;
                    if (nota >= 70) {
                        estado = "Aprobado";
                    } else {
                        estado = "Reprobado";
                    }

                    //Condicion multiple y anidada
                    int rango = (int) (nota / 10);
                    String nivel;
                    switch (rango) {
                        case 10:
                        case 9:
                            nivel = "Excelente";
                            break;
                        case 8:
                        case 7:
                            if (nota >= 75) {
                                nivel = "Muy Bueno";
                            } else {
                                nivel = "Bueno";
                            }
                            break;
                        default:
                            if (nota >= 50) {
                                nivel = "Supletorio";
                            } else {
                                nivel = "Deficiente";
                            }
                            break;
                    }
                    System.out.println("Registro: " + estado + " - Nivel: " + nivel);
                }

                float prom_est = suma_est / 5;
                System.out.println("Promedio parcial del estudiante " + i + ": " + prom_est);
            }

            //Calculos finales y clasificacion general
            float prom_general;
            if (cant_validos > 0) {
                prom_general = suma_general / cant_validos;
            } else {
                prom_general = 0;
            }

            String clasif_final;
            if (prom_general >= 85) {
                clasif_final = "Rendimiento Sobresaliente";
            } else {
                if (prom_general >= 70) {
                    clasif_final = "Rendimiento Aceptable";
                } else {
                    clasif_final = "Rendimiento Bajo";
                }
            }

            //Mostrar informe final
            System.out.println("=== INFORME GENERAL DE CALIFICACIONES ===");
            System.out.println("Total de registros procesados: " + total_procesados);
            System.out.println("Cantidad de registros validos: " + cant_validos);
            System.out.println("Cantidad de registros rechazados: " + cant_rechazados);
            System.out.println("Promedio general: " + prom_general);
            System.out.println("Mayor nota registrada: " + mayor_nota);
            System.out.println("Menor nota registrada: " + menor_nota);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea repetir el proceso? (S/N):");
            opcion = sc.next();
        } while (opcion.equals("S") || opcion.equals("s"));
        sc.close();
    }


}
