import java.util.Scanner;
public class Ejercicio_199 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Iniciar Hacer-Mientras para permitir repetir las operaciones bancarias.
        //2. Solicitar cantidad de clientes y procesar 5 registros de saldo por cada cliente.
        //3. Validar con Mientras que el saldo este entre 0 y 10000 dolares.
        //4. Clasificar saldos usando Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Presentar resumen parcial por cliente y el informe financiero final.

        String repetir;
        do {
            int tot_procesados = 0;
            int cant_val = 0;
            int cant_rech = 0;
            float suma_saldos = 0;
            float saldo_max = -1;
            float saldo_min = 10001;

            System.out.println("Ingrese cantidad de clientes:");
            int cant_clientes = sc.nextInt();

            for (int i = 1; i <= cant_clientes; i++) {
                float suma_cli = 0;
                System.out.println("--- CLIENTE " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese saldo " + j + " (0 a 10000):");
                    float saldo = sc.nextFloat();
                    tot_procesados = tot_procesados + 1;

                    while ((saldo < 0) || (saldo > 10000)) {
                        cant_rech = cant_rech + 1;
                        System.out.println("Saldo fuera de limite. Ingrese entre 0 y 10000:");
                        saldo = sc.nextFloat();
                        tot_procesados = tot_procesados + 1;
                    }

                    cant_val = cant_val + 1;
                    suma_cli = suma_cli + saldo;
                    suma_saldos = suma_saldos + saldo;

                    if (saldo > saldo_max) {
                        saldo_max = saldo;
                    }
                    if (saldo < saldo_min) {
                        saldo_min = saldo;
                    }

                    //Condicion simple
                    if (saldo == 10000) {
                        System.out.println("Cliente alcanzo el tope maximo de cuenta.");
                    }

                    //Condicion doble
                    String tipo_cta;
                    if (saldo >= 1000) {
                        tipo_cta = "Cuenta Activa";
                    } else {
                        tipo_cta = "Saldo Minimo";
                    }

                    //Condicion multiple y anidada
                    int escala = (int) (saldo / 2000);
                    String perfil;
                    switch (escala) {
                        case 5:
                        case 4:
                            perfil = "Cliente Preferencial";
                            break;
                        case 3:
                        case 2:
                            if (saldo >= 5000) {
                                perfil = "Cliente Gold";
                            } else {
                                perfil = "Cliente Plata";
                            }
                            break;
                        default:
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
                System.out.println("Promedio saldo cliente " + i + ": $" + prom_cli);
            }

            float prom_gral;
            if (cant_val > 0) {
                prom_gral = suma_saldos / cant_val;
            } else {
                prom_gral = 0;
            }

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
            System.out.println("Registros validos: " + cant_val);
            System.out.println("Registros rechazados: " + cant_rech);
            System.out.println("Promedio general de saldos: $" + prom_gral);
            System.out.println("Mayor saldo: $" + saldo_max);
            System.out.println("Menor saldo: $" + saldo_min);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea repetir la consulta bancaria? (S/N):");
            repetir = sc.next();
        } while (repetir.equals("S") || repetir.equals("s"));
        sc.close();
    }
}
