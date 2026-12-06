import java.util.Scanner;
public class Ejercicio_204 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para permitir repetir el triaje hospitalario.
        //2. Solicitar cantidad de pacientes y capturar grupos de 5 registros de prioridad.
        //3. Validar con Mientras que el nivel de prioridad este entre 1 y 100 puntos.
        //4. Clasificar la atencion con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar resultados parciales por paciente y el informe medico general.

        String seguir;
        do {
            int tot_reg = 0;
            int reg_validos = 0;
            int reg_rechazados = 0;
            float suma_prio = 0;
            float prio_mayor = 0; 
            float prio_menor = 101;

            System.out.println("Ingrese cantidad de pacientes:");
            int cant_pacientes = sc.nextInt();

            for (int i = 1; i <= cant_pacientes; i++) {
                float suma_pac = 0;
                System.out.println("--- PACIENTE " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese nivel de prioridad registro " + j + " (1 a 100):");
                    float prioridad = sc.nextFloat();
                    tot_reg = tot_reg + 1;

                    while ((prioridad < 1) || (prioridad > 100)) {
                        reg_rechazados = reg_rechazados + 1;
                        System.out.println("Valor invalido. Ingrese prioridad entre 1 y 100:");
                        prioridad = sc.nextFloat();
                        tot_reg = tot_reg + 1;
                    }

                    reg_validos = reg_validos + 1;
                    suma_pac = suma_pac + prioridad;
                    suma_prio = suma_prio + prioridad;

                    if (prioridad > prio_mayor) {
                        prio_mayor = prioridad;
                    }
                    if (prioridad < prio_menor) {
                        prio_menor = prioridad;
                    }

                    //Condicion simple
                    if (prioridad >= 90) {
                        System.out.println("EMERGENCIA: Atencion medica inmediata!");
                    }

                    //Condicion doble
                    String area;
                    if (prioridad >= 50) {
                        area = "Area de Urgencias";
                    } else {
                        area = "Consulta Externa";
                    }

                    //Condicion multiple y anidada
                    int nivel_t = (int) (prioridad / 20);
                    String triaje;
                    switch (nivel_t) {
                        case 5:
                        case 4:
                            triaje = "Codigo Rojo (Critico)";
                            break;
                        case 3:
                        case 2:
                            if (prioridad >= 60) {
                                triaje = "Codigo Naranja (Urgente)";
                            } else {
                                triaje = "Codigo Amarillo (Moderado)";
                            }
                            break;
                        default:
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
                System.out.println("Promedio prioridad paciente " + i + ": " + prom_pac);
            }

            float prom_gral;
            if (reg_validos > 0) {
                prom_gral = suma_prio / reg_validos;
            } else {
                prom_gral = 0;
            }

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
            System.out.println("Registros validos: " + reg_validos);
            System.out.println("Registros rechazados: " + reg_rechazados);
            System.out.println("Promedio general de prioridad: " + prom_gral);
            System.out.println("Mayor prioridad: " + prio_mayor);
            System.out.println("Menor prioridad: " + prio_menor);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea procesar otro turno medico? (S/N):");
            seguir = sc.next();
        } while (seguir.equals("S") || seguir.equals("s"));
        sc.close();
    }
}
