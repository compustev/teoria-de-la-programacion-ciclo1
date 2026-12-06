import java.util.Scanner;
public class Ejercicio_203 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para permitir repetir la lectura de medidores.
        //2. Solicitar cantidad de medidores y registrar grupos de 5 lecturas de consumo.
        //3. Validar con Mientras que el consumo este entre 1 y 1000 kWh.
        //4. Clasificar el consumo con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar parciales por medidor y el informe energetico final.

        String op;
        do {
            int tot_lecturas = 0;
            int val_lecturas = 0;
            int rech_lecturas = 0;
            float suma_kwh = 0;
            float kwh_mayor = 0;
            float kwh_menor = 1001;

            System.out.println("Ingrese cantidad de medidores:");
            int cant_medidores = sc.nextInt();

            for (int i = 1; i <= cant_medidores; i++) {
                float kwh_med = 0;
                System.out.println("--- MEDIDOR " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese consumo lectura " + j + " (1 a 1000 kWh):");
                    float consumo = sc.nextFloat();
                    tot_lecturas = tot_lecturas + 1;

                    while ((consumo < 1) || (consumo > 1000)) {
                        rech_lecturas = rech_lecturas + 1;
                        System.out.println("Lectura erronea. Ingrese entre 1 y 1000 kWh:");
                        consumo = sc.nextFloat();
                        tot_lecturas = tot_lecturas + 1;
                    }

                    val_lecturas = val_lecturas + 1;
                    kwh_med = kwh_med + consumo;
                    suma_kwh = suma_kwh + consumo;

                    if (consumo > kwh_mayor) {
                        kwh_mayor = consumo;
                    }
                    if (consumo < kwh_menor) {
                        kwh_menor = consumo;
                    }

                    //Condicion simple
                    if (consumo >= 900) {
                        System.out.println("AVISO: Pico de sobreconsumo detectado!");
                    }

                    //Condicion doble
                    String tarifa;
                    if (consumo <= 300) {
                        tarifa = "Tarifa Subsidiada";
                    } else {
                        tarifa = "Tarifa Comercial";
                    }

                    //Condicion multiple y anidada
                    int rango_kwh = (int) (consumo / 200);
                    String nivel_cons;
                    switch (rango_kwh) {
                        case 5:
                        case 4:
                            nivel_cons = "Consumo Extremo";
                            break;
                        case 3:
                        case 2:
                            if (consumo >= 500) {
                                nivel_cons = "Consumo Alto";
                            } else {
                                nivel_cons = "Consumo Moderado";
                            }
                            break;
                        default:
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
                System.out.println("Total medidor " + i + ": " + kwh_med + " kWh | Promedio: " + prom_med + " kWh");
            }

            float prom_gral;
            if (val_lecturas > 0) {
                prom_gral = suma_kwh / val_lecturas;
            } else {
                prom_gral = 0;
            }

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
            System.out.println("Registros validos: " + val_lecturas);
            System.out.println("Registros rechazados: " + rech_lecturas);
            System.out.println("Promedio general: " + prom_gral + " kWh");
            System.out.println("Mayor consumo: " + kwh_mayor + " kWh");
            System.out.println("Menor consumo: " + kwh_menor + " kWh");
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea evaluar otro sector electrico? (S/N):");
            op = sc.next();
        } while (op.equals("S") || op.equals("s"));
        sc.close();
    }
}
