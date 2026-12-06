import java.util.Scanner;
public class Ejercicio_201 {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para permitir repetir el control de rutas.
        //2. Leer cantidad de conductores y registrar grupos de 5 viajes por conductor.
        //3. Validar con Mientras que la distancia este entre 1 y 500 kilometros.
        //4. Clasificar cada viaje con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar kilometraje por conductor y el reporte general de transporte.

        String resp;
        do {
            int tot_viajes = 0;
            int val_viajes = 0;
            int rech_viajes = 0;
            float suma_km = 0;
            float km_mayor = 0;
            float km_menor = 501;

            System.out.println("Ingrese cantidad de conductores:");
            int cant_conductores = sc.nextInt();

            for (int i = 1; i <= cant_conductores; i++) {
                float km_cond = 0;
                System.out.println("--- CONDUCTOR " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese distancia viaje " + j + " (1 a 500 km):");
                    float dist = sc.nextFloat();
                    tot_viajes = tot_viajes + 1;

                    while ((dist < 1) || (dist > 500)) {
                        rech_viajes = rech_viajes + 1;
                        System.out.println("Distancia invalida. Ingrese entre 1 y 500 km:");
                        dist = sc.nextFloat();
                        tot_viajes = tot_viajes + 1;
                    }

                    val_viajes = val_viajes + 1;
                    km_cond = km_cond + dist;
                    suma_km = suma_km + dist;

                    if (dist > km_mayor) {
                        km_mayor = dist;
                    }
                    if (dist < km_menor) {
                        km_menor = dist;
                    }

                    //Condicion simple
                    if (dist >= 450) {
                        System.out.println("Viaje de larga distancia: requiere descanso.");
                    }

                    //Condicion doble
                    String tipo_ruta;
                    if (dist >= 150) {
                        tipo_ruta = "Ruta Interprovincial";
                    } else {
                        tipo_ruta = "Ruta Local";
                    }

                    //Condicion multiple y anidada
                    int tramo = (int) (dist / 100);
                    String cat_viaje;
                    switch (tramo) {
                        case 5:
                        case 4:
                            cat_viaje = "Trayecto Extenso";
                            break;
                        case 3:
                        case 2:
                            if (dist >= 250) {
                                cat_viaje = "Trayecto Largo";
                            } else {
                                cat_viaje = "Trayecto Medio";
                            }
                            break;
                        default:
                            if (dist >= 50) {
                                cat_viaje = "Trayecto Corto";
                            } else {
                                cat_viaje = "Trayecto Urbano";
                            }
                            break;
                    }
                    System.out.println("Tipo: " + tipo_ruta + " | Categoria: " + cat_viaje);
                }

                float prom_cond = km_cond / 5;
                System.out.println("Total conductor " + i + ": " + km_cond + " km | Promedio: " + prom_cond + " km");
            }

            float prom_gral;
            if (val_viajes > 0) {
                prom_gral = suma_km / val_viajes;
            } else {
                prom_gral = 0;
            }

            String clasif_final;
            if (prom_gral >= 300) {
                clasif_final = "Flota de Largo Alcance";
            } else {
                if (prom_gral >= 120) {
                    clasif_final = "Flota de Alcance Mixto";
                } else {
                    clasif_final = "Flota de Distribucion Urbana";
                }
            }

            System.out.println("=== INFORME DE OPERACIONES DE TRANSPORTE ===");
            System.out.println("Total procesado: " + tot_viajes);
            System.out.println("Registros validos: " + val_viajes);
            System.out.println("Registros rechazados: " + rech_viajes);
            System.out.println("Promedio distancia: " + prom_gral + " km");
            System.out.println("Mayor distancia: " + km_mayor + " km");
            System.out.println("Menor distancia: " + km_menor + " km");
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea registrar otra flota? (S/N):");
            resp = sc.next();
        } while (resp.equals("S") || resp.equals("s"));
        sc.close();
    }
}
