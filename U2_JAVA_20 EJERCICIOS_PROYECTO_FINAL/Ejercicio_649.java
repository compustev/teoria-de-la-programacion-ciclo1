import java.util.Scanner;
public class Ejercicio_649 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Iniciar Hacer-Mientras para administrar el menu de operaciones bancarias.
        //2. Solicitar cantidad de clientes y procesar grupos de 5 saldos con ciclos Para anidados.
        //3. Validar con Mientras que el saldo este entre 0 y 10000 dolares.
        //4. Clasificar saldos usando Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Presentar resumen parcial por cliente, informe financiero general, comparaciones y reinicio.

        int datos_cargados = 0;
        int cant_clientes = 0;
        int tot_procesados = 0;
        int cant_val = 0;
        int cant_rech = 0;
        float suma_saldos = 0;
        float saldo_max = -1;
        float saldo_min = 10001;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 10001;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_pref = 0;
        int c_gold_plata = 0;
        int c_basica = 0;
        int opcion;

        do {
            System.out.println("=== MENU SISTEMA BANCARIO ===");
            System.out.println("1. Registrar clientes y saldos");
            System.out.println("2. Consultar informe financiero general");
            System.out.println("3. Consultar comparacion entre clientes");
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
                    tot_procesados = 0;
                    cant_val = 0;
                    cant_rech = 0;
                    suma_saldos = 0;
                    saldo_max = -1;
                    saldo_min = 10001;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 10001;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_pref = 0;
                    c_gold_plata = 0;
                    c_basica = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de clientes (minimo 1):");
                    cant_clientes = sc.nextInt();
                    while (cant_clientes <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_clientes = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_clientes; i++) {
                        float suma_cli = 0;
                        float mayor_grupo = -1;
                        float menor_grupo = 10001;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- CLIENTE " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese saldo " + j + " (0 a 10000):");
                            float saldo = sc.nextFloat();
                            tot_procesados = tot_procesados + 1;

                            while ((saldo < 0) || (saldo > 10000)) {
                                cant_rech = cant_rech + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Saldo fuera de limite. Ingrese entre 0 y 10000:");
                                saldo = sc.nextFloat();
                                tot_procesados = tot_procesados + 1;
                            }

                            cant_val = cant_val + 1;
                            suma_cli = suma_cli + saldo;
                            suma_saldos = suma_saldos + saldo;

                            if (saldo > saldo_max) {
                                saldo_max = saldo;
                                grupo_mayor = i;
                            }
                            if (saldo < saldo_min) {
                                saldo_min = saldo;
                                grupo_menor = i;
                            }
                            if (saldo > mayor_grupo) {
                                mayor_grupo = saldo;
                            }
                            if (saldo < menor_grupo) {
                                menor_grupo = saldo;
                            }

                            if (saldo == 10000) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("Cliente alcanzo el tope maximo de cuenta.");
                            }

                            String tipo_cta;
                            if (saldo >= 1000) {
                                tipo_cta = "Cuenta Activa";
                            } else {
                                tipo_cta = "Saldo Minimo";
                            }

                            int escala = (int) (saldo / 2000);
                            String perfil;
                            switch (escala) {
                                case 5:
                                case 4:
                                    perfil = "Cliente Preferencial";
                                    c_pref = c_pref + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_gold_plata = c_gold_plata + 1;
                                    if ((saldo >= 5000) && (i == 1)) {
                                        perfil = "Cliente Gold (Banca VIP)";
                                    } else {
                                        if (saldo >= 5000) {
                                            perfil = "Cliente Gold";
                                        } else {
                                            perfil = "Cliente Plata";
                                        }
                                    }
                                    break;
                                default:
                                    c_basica = c_basica + 1;
                                    if (saldo >= 500) {
                                        perfil = "Cliente Estandar";
                                    } else {
                                        perfil = "Cuenta Basica";
                                    }
                                    break;
                            }
                            System.out.println("Estado: " + tipo_cta + " | Perfil: " + perfil);
                        }

                        float prom_cli = suma_cli / 5;
                        if (prom_cli > mejor_prom) {
                            mejor_prom = prom_cli;
                            mejor_grupo = i;
                        }
                        if (prom_cli < peor_prom) {
                            peor_prom = prom_cli;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL CLIENTE " + i + " ===");
                        System.out.println("Saldo acumulado: $" + suma_cli + " | Promedio: $" + prom_cli);
                        System.out.println("Mayor saldo: $" + mayor_grupo + " | Menor saldo: $" + menor_grupo);
                        System.out.println("Topes maximos: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer cliente evaluado.");
                        } else {
                            if (prom_cli > prom_anterior) {
                                System.out.println("Comparacion: Saldo promedio mayor al cliente anterior.");
                            } else {
                                System.out.println("Comparacion: Saldo promedio menor o igual al cliente anterior.");
                            }
                        }
                        prom_anterior = prom_cli;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (cant_val == 0)) {
                        System.out.println("No existen transacciones registradas. Use la opcion 1.");
                    } else {
                        float prom_gral = suma_saldos / cant_val;
                        float porc_val = (cant_val * 100) / tot_procesados;
                        float porc_rech = (cant_rech * 100) / tot_procesados;
                        float porc_pref = (c_pref * 100) / cant_val;

                        String clasif_final;
                        if (prom_gral >= 6000) {
                            clasif_final = "Liquidez Bancaria Alta";
                        } else {
                            if (prom_gral >= 2500) {
                                clasif_final = "Liquidez Bancaria Media";
                            } else {
                                clasif_final = "Liquidez Bancaria Baja";
                            }
                        }

                        System.out.println("=== INFORME FINANCIERO BANCARIO ===");
                        System.out.println("Total procesado: " + tot_procesados);
                        System.out.println("Validos: " + cant_val + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + cant_rech + " (" + porc_rech + "%)");
                        System.out.println("Capital total registrado: $" + suma_saldos);
                        System.out.println("Promedio general de saldos: $" + prom_gral);
                        System.out.println("Mayor saldo: $" + saldo_max + " (Cliente " + grupo_mayor + ")");
                        System.out.println("Menor saldo: $" + saldo_min + " (Cliente " + grupo_menor + ")");
                        System.out.println("Cuentas en tope maximo ($10000): " + total_especiales);
                        System.out.println("Distribucion -> Preferencial: " + c_pref + " (" + porc_pref + "%) | Gold/Plata: " + c_gold_plata + " | Estandar/Basica: " + c_basica);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen clientes registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE CLIENTES ===");
                        System.out.println("Clientes evaluados: " + cant_clientes);
                        System.out.println("Mayor liquidez: Cliente " + mejor_grupo + " con promedio $" + mejor_prom);
                        System.out.println("Menor liquidez: Cliente " + peor_grupo + " con promedio $" + peor_prom);
                        System.out.println("Diferencia de saldos promedio: $" + diferencia);
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_clientes = 0;
                    tot_procesados = 0;
                    cant_val = 0;
                    cant_rech = 0;
                    suma_saldos = 0;
                    System.out.println("Registros bancarios reiniciados correctamente.");
                    break;

                case 5:
                    System.out.println("Finalizando sistema bancario...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}