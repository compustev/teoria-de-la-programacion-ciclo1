import java.util.Scanner;
public class Ejercicio_654 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para administrar el menu del triaje hospitalario.
        //2. Solicitar cantidad de pacientes y capturar grupos de 5 registros con ciclos Para anidados.
        //3. Validar con Mientras que el nivel de prioridad este entre 1 y 100 puntos.
        //4. Clasificar la atencion con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar parciales por paciente, informe medico general, comparacion y reinicio.

        int datos_cargados = 0;
        int cant_pacientes = 0;
        int tot_reg = 0;
        int reg_validos = 0;
        int reg_rechazados = 0;
        float suma_prio = 0;
        float prio_mayor = 0;
        float prio_menor = 101;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 101;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_rojo = 0;
        int c_nar_ama = 0;
        int c_ver_azu = 0;
        int opcion;

        do {
            System.out.println("=== MENU SISTEMA HOSPITALARIO ===");
            System.out.println("1. Registrar pacientes y prioridades");
            System.out.println("2. Consultar informe hospitalario general");
            System.out.println("3. Consultar comparacion entre pacientes");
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
                    tot_reg = 0;
                    reg_validos = 0;
                    reg_rechazados = 0;
                    suma_prio = 0;
                    prio_mayor = 0;
                    prio_menor = 101;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 101;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_rojo = 0;
                    c_nar_ama = 0;
                    c_ver_azu = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de pacientes (minimo 1):");
                    cant_pacientes = sc.nextInt();
                    while (cant_pacientes <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_pacientes = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_pacientes; i++) {
                        float suma_pac = 0;
                        float mayor_grupo = 0;
                        float menor_grupo = 101;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- PACIENTE " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese nivel de prioridad registro " + j + " (1 a 100):");
                            float prioridad = sc.nextFloat();
                            tot_reg = tot_reg + 1;

                            while ((prioridad < 1) || (prioridad > 100)) {
                                reg_rechazados = reg_rechazados + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Valor invalido. Ingrese prioridad entre 1 y 100:");
                                prioridad = sc.nextFloat();
                                tot_reg = tot_reg + 1;
                            }

                            reg_validos = reg_validos + 1;
                            suma_pac = suma_pac + prioridad;
                            suma_prio = suma_prio + prioridad;

                            if (prioridad > prio_mayor) {
                                prio_mayor = prioridad;
                                grupo_mayor = i;
                            }
                            if (prioridad < prio_menor) {
                                prio_menor = prioridad;
                                grupo_menor = i;
                            }
                            if (prioridad > mayor_grupo) {
                                mayor_grupo = prioridad;
                            }
                            if (prioridad < menor_grupo) {
                                menor_grupo = prioridad;
                            }

                            if (prioridad >= 90) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("EMERGENCIA: Atencion medica inmediata!");
                            }

                            String area;
                            if (prioridad >= 50) {
                                area = "Area de Urgencias";
                            } else {
                                area = "Consulta Externa";
                            }

                            int nivel_t = (int) (prioridad / 20);
                            String triaje;
                            switch (nivel_t) {
                                case 5:
                                case 4:
                                    triaje = "Codigo Rojo (Critico)";
                                    c_rojo = c_rojo + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_nar_ama = c_nar_ama + 1;
                                    if ((prioridad >= 60) && (i == 1)) {
                                        triaje = "Codigo Naranja (Pabellon Central)";
                                    } else {
                                        if (prioridad >= 60) {
                                            triaje = "Codigo Naranja (Urgente)";
                                        } else {
                                            triaje = "Codigo Amarillo (Moderado)";
                                        }
                                    }
                                    break;
                                default:
                                    c_ver_azu = c_ver_azu + 1;
                                    if (prioridad >= 20) {
                                        triaje = "Codigo Verde (Leve)";
                                    } else {
                                        triaje = "Codigo Azul (No Urgente)";
                                    }
                                    break;
                            }
                            System.out.println("Destino: " + area + " | Clasificacion: " + triaje);
                        }

                        float prom_pac = suma_pac / 5;
                        if (prom_pac > mejor_prom) {
                            mejor_prom = prom_pac;
                            mejor_grupo = i;
                        }
                        if (prom_pac < peor_prom) {
                            peor_prom = prom_pac;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL PACIENTE " + i + " ===");
                        System.out.println("Puntos acumulados: " + suma_pac + " | Promedio prioridad: " + prom_pac);
                        System.out.println("Mayor prioridad: " + mayor_grupo + " | Menor prioridad: " + menor_grupo);
                        System.out.println("Emergencias inmediatas: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer paciente evaluado.");
                        } else {
                            if (prom_pac > prom_anterior) {
                                System.out.println("Comparacion: Mayor gravedad promedio que el paciente anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual gravedad que el paciente anterior.");
                            }
                        }
                        prom_anterior = prom_pac;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (reg_validos == 0)) {
                        System.out.println("No existen registros medicos. Use la opcion 1.");
                    } else {
                        float prom_gral = suma_prio / reg_validos;
                        float porc_val = (reg_validos * 100) / tot_reg;
                        float porc_rech = (reg_rechazados * 100) / tot_reg;
                        float porc_rojo = (c_rojo * 100) / reg_validos;

                        String clasif_final;
                        if (prom_gral >= 70) {
                            clasif_final = "Alerta Hospitalaria Alta";
                        } else {
                            if (prom_gral >= 40) {
                                clasif_final = "Demanda Hospitalaria Moderada";
                            } else {
                                clasif_final = "Atencion Hospitalaria Estable";
                            }
                        }

                        System.out.println("=== INFORME HOSPITALARIO GENERAL ===");
                        System.out.println("Total procesado: " + tot_reg);
                        System.out.println("Validos: " + reg_validos + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + reg_rechazados + " (" + porc_rech + "%)");
                        System.out.println("Suma total de prioridad: " + suma_prio);
                        System.out.println("Promedio general de prioridad: " + prom_gral);
                        System.out.println("Mayor prioridad: " + prio_mayor + " (Paciente " + grupo_mayor + ")");
                        System.out.println("Menor prioridad: " + prio_menor + " (Paciente " + grupo_menor + ")");
                        System.out.println("Emergencias inmediatas (>=90): " + total_especiales);
                        System.out.println("Distribucion -> Codigo Rojo: " + c_rojo + " (" + porc_rojo + "%) | Naranja/Amarillo: " + c_nar_ama + " | Verde/Azul: " + c_ver_azu);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen pacientes registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE PACIENTES ===");
                        System.out.println("Pacientes evaluados: " + cant_pacientes);
                        System.out.println("Paciente mas critico: Paciente " + mejor_grupo + " (promedio " + mejor_prom + " pts)");
                        System.out.println("Paciente mas estable: Paciente " + peor_grupo + " (promedio " + peor_prom + " pts)");
                        System.out.println("Diferencia de prioridad: " + diferencia + " puntos");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_pacientes = 0;
                    tot_reg = 0;
                    reg_validos = 0;
                    reg_rechazados = 0;
                    suma_prio = 0;
                    System.out.println("Registros hospitalarios reiniciados correctamente.");
                    break;

                case 5:
                    System.out.println("Cerrando sistema hospitalario...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}