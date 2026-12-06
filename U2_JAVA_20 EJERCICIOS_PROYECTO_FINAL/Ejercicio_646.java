import java.util.Scanner;
public class Ejercicio_646 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Iniciar variables globales en cero y controlar el menu interactivo con Hacer-Mientras.
        //2. En la opcion 1, leer cantidad de estudiantes y procesar grupos de 5 notas con ciclos Para anidados.
        //3. Validar cada nota entre 0 y 100 con Mientras, contando validos y rechazados por grupo y general.
        //4. Clasificar con Si simple, Si-Sino doble, Segun multiple y Si anidado, comparando grupos entre si.
        //5. Permitir consultar informes, comparar resultados, reiniciar datos o salir de forma controlada.

        int datos_cargados = 0;
        int cant_estudiantes = 0;
        int total_procesados = 0;
        int cant_validos = 0;
        int cant_rechazados = 0;
        float suma_general = 0;
        float mayor_nota = -1;
        float menor_nota = 101;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 101;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_excelente = 0;
        int c_bueno = 0;
        int c_bajo = 0;
        int opcion;

        do {
            System.out.println("=== MENU SISTEMA DE CALIFICACIONES ===");
            System.out.println("1. Registrar estudiantes y notas");
            System.out.println("2. Consultar informe general");
            System.out.println("3. Consultar comparacion entre grupos");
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
                    total_procesados = 0;
                    cant_validos = 0;
                    cant_rechazados = 0;
                    suma_general = 0;
                    mayor_nota = -1;
                    menor_nota = 101;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 101;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_excelente = 0;
                    c_bueno = 0;
                    c_bajo = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de estudiantes (minimo 1):");
                    cant_estudiantes = sc.nextInt();
                    while (cant_estudiantes <= 0) {
                        System.out.println("Error, cantidad invalida. Ingrese nuevamente:");
                        cant_estudiantes = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_estudiantes; i++) {
                        float suma_est = 0;
                        float mayor_grupo = -1;
                        float menor_grupo = 101;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- PROCESANDO ESTUDIANTE " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese nota " + j + " (0 a 100):");
                            float nota = sc.nextFloat();
                            total_procesados = total_procesados + 1;

                            while ((nota < 0) || (nota > 100)) {
                                cant_rechazados = cant_rechazados + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Error, nota fuera de rango. Ingrese nuevamente:");
                                nota = sc.nextFloat();
                                total_procesados = total_procesados + 1;
                            }

                            cant_validos = cant_validos + 1;
                            suma_est = suma_est + nota;
                            suma_general = suma_general + nota;

                            if (nota > mayor_nota) {
                                mayor_nota = nota;
                                grupo_mayor = i;
                            }
                            if (nota < menor_nota) {
                                menor_nota = nota;
                                grupo_menor = i;
                            }
                            if (nota > mayor_grupo) {
                                mayor_grupo = nota;
                            }
                            if (nota < menor_grupo) {
                                menor_grupo = nota;
                            }

                            if (nota == 100) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("Nota perfecta alcanzada.");
                            }

                            String estado;
                            if (nota >= 70) {
                                estado = "Aprobado";
                            } else {
                                estado = "Reprobado";
                            }

                            int rango = (int) (nota / 10);
                            String nivel;
                            switch (rango) {
                                case 10:
                                case 9:
                                    nivel = "Excelente";
                                    c_excelente = c_excelente + 1;
                                    break;
                                case 8:
                                case 7:
                                    c_bueno = c_bueno + 1;
                                    if ((nota >= 75) && (i == 1)) {
                                        nivel = "Muy Bueno (Grupo Base)";
                                    } else {
                                        if (nota >= 75) {
                                            nivel = "Muy Bueno";
                                        } else {
                                            nivel = "Bueno";
                                        }
                                    }
                                    break;
                                default:
                                    c_bajo = c_bajo + 1;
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
                        if (prom_est > mejor_prom) {
                            mejor_prom = prom_est;
                            mejor_grupo = i;
                        }
                        if (prom_est < peor_prom) {
                            peor_prom = prom_est;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL ESTUDIANTE " + i + " ===");
                        System.out.println("Total puntos: " + suma_est + " | Promedio: " + prom_est);
                        System.out.println("Mayor grupo: " + mayor_grupo + " | Menor grupo: " + menor_grupo);
                        System.out.println("Especiales: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer grupo registrado.");
                        } else {
                            if (prom_est > prom_anterior) {
                                System.out.println("Comparacion: Supero al estudiante anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual al estudiante anterior.");
                            }
                        }
                        prom_anterior = prom_est;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (cant_validos == 0)) {
                        System.out.println("No existen datos procesados. Registre primero en la opcion 1.");
                    } else {
                        float prom_general = suma_general / cant_validos;
                        float porc_val = (cant_validos * 100) / total_procesados;
                        float porc_rech = (cant_rechazados * 100) / total_procesados;
                        float porc_exc = (c_excelente * 100) / cant_validos;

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

                        System.out.println("=== INFORME GENERAL DE CALIFICACIONES ===");
                        System.out.println("Total procesados: " + total_procesados);
                        System.out.println("Validos: " + cant_validos + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + cant_rechazados + " (" + porc_rech + "%)");
                        System.out.println("Suma total de puntos: " + suma_general);
                        System.out.println("Promedio general: " + prom_general);
                        System.out.println("Mayor nota: " + mayor_nota + " (Estudiante " + grupo_mayor + ")");
                        System.out.println("Menor nota: " + menor_nota + " (Estudiante " + grupo_menor + ")");
                        System.out.println("Notas especiales (100): " + total_especiales);
                        System.out.println("Distribucion -> Excelente: " + c_excelente + " (" + porc_exc + "%) | Bueno/Muy Bueno: " + c_bueno + " | Supletorio/Deficiente: " + c_bajo);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen grupos registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE GRUPOS ===");
                        System.out.println("Total de grupos evaluados: " + cant_estudiantes);
                        System.out.println("Mejor estudiante: Grupo " + mejor_grupo + " con promedio " + mejor_prom);
                        System.out.println("Menor estudiante: Grupo " + peor_grupo + " con promedio " + peor_prom);
                        System.out.println("Brecha de rendimiento: " + diferencia + " puntos");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_estudiantes = 0;
                    total_procesados = 0;
                    cant_validos = 0;
                    cant_rechazados = 0;
                    suma_general = 0;
                    System.out.println("Sistema reiniciado correctamente sin errores.");
                    break;

                case 5:
                    System.out.println("Finalizando sistema de calificaciones de manera controlada...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}