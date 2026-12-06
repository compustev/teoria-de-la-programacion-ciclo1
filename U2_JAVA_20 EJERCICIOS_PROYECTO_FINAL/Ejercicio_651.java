import java.util.Scanner;
public class Ejercicio_651 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para administrar el menu del sistema de transporte.
        //2. Leer cantidad de conductores y registrar grupos de 5 viajes con ciclos Para anidados.
        //3. Validar con Mientras que la distancia este entre 1 y 500 kilometros.
        //4. Clasificar cada viaje con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar parciales por conductor, reporte general de flota, comparacion y reinicio.

        int datos_cargados = 0;
        int cant_conductores = 0;
        int tot_viajes = 0;
        int val_viajes = 0;
        int rech_viajes = 0;
        float suma_km = 0;
        float km_mayor = 0;
        float km_menor = 501;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 501;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_extenso = 0;
        int c_largo_medio = 0;
        int c_corto_urb = 0;
        int opcion;

        do {
            System.out.println("=== MENU SISTEMA DE TRANSPORTE ===");
            System.out.println("1. Registrar conductores y viajes");
            System.out.println("2. Consultar informe general de transporte");
            System.out.println("3. Consultar comparacion entre conductores");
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
                    tot_viajes = 0;
                    val_viajes = 0;
                    rech_viajes = 0;
                    suma_km = 0;
                    km_mayor = 0;
                    km_menor = 501;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 501;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_extenso = 0;
                    c_largo_medio = 0;
                    c_corto_urb = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de conductores (minimo 1):");
                    cant_conductores = sc.nextInt();
                    while (cant_conductores <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_conductores = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_conductores; i++) {
                        float km_cond = 0;
                        float mayor_grupo = 0;
                        float menor_grupo = 501;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- CONDUCTOR " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese distancia viaje " + j + " (1 a 500 km):");
                            float dist = sc.nextFloat();
                            tot_viajes = tot_viajes + 1;

                            while ((dist < 1) || (dist > 500)) {
                                rech_viajes = rech_viajes + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Distancia invalida. Ingrese entre 1 y 500 km:");
                                dist = sc.nextFloat();
                                tot_viajes = tot_viajes + 1;
                            }

                            val_viajes = val_viajes + 1;
                            km_cond = km_cond + dist;
                            suma_km = suma_km + dist;

                            if (dist > km_mayor) {
                                km_mayor = dist;
                                grupo_mayor = i;
                            }
                            if (dist < km_menor) {
                                km_menor = dist;
                                grupo_menor = i;
                            }
                            if (dist > mayor_grupo) {
                                mayor_grupo = dist;
                            }
                            if (dist < menor_grupo) {
                                menor_grupo = dist;
                            }

                            if (dist >= 450) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("Viaje de larga distancia: requiere descanso.");
                            }

                            String tipo_ruta;
                            if (dist >= 150) {
                                tipo_ruta = "Ruta Interprovincial";
                            } else {
                                tipo_ruta = "Ruta Local";
                            }

                            int tramo = (int) (dist / 100);
                            String cat_viaje;
                            switch (tramo) {
                                case 5:
                                case 4:
                                    cat_viaje = "Trayecto Extenso";
                                    c_extenso = c_extenso + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_largo_medio = c_largo_medio + 1;
                                    if ((dist >= 250) && (i == 1)) {
                                        cat_viaje = "Trayecto Largo (Flota Norte)";
                                    } else {
                                        if (dist >= 250) {
                                            cat_viaje = "Trayecto Largo";
                                        } else {
                                            cat_viaje = "Trayecto Medio";
                                        }
                                    }
                                    break;
                                default:
                                    c_corto_urb = c_corto_urb + 1;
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
                        if (prom_cond > mejor_prom) {
                            mejor_prom = prom_cond;
                            mejor_grupo = i;
                        }
                        if (prom_cond < peor_prom) {
                            peor_prom = prom_cond;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL CONDUCTOR " + i + " ===");
                        System.out.println("Total recorrido: " + km_cond + " km | Promedio: " + prom_cond + " km");
                        System.out.println("Mayor viaje: " + mayor_grupo + " km | Menor viaje: " + menor_grupo + " km");
                        System.out.println("Viajes con descanso: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer conductor registrado.");
                        } else {
                            if (prom_cond > prom_anterior) {
                                System.out.println("Comparacion: Recorrio mas en promedio que el conductor anterior.");
                            } else {
                                System.out.println("Comparacion: Recorrio menos o igual que el conductor anterior.");
                            }
                        }
                        prom_anterior = prom_cond;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (val_viajes == 0)) {
                        System.out.println("No existen viajes registrados. Use la opcion 1.");
                    } else {
                        float prom_gral = suma_km / val_viajes;
                        float porc_val = (val_viajes * 100) / tot_viajes;
                        float porc_rech = (rech_viajes * 100) / tot_viajes;
                        float porc_ext = (c_extenso * 100) / val_viajes;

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
                        System.out.println("Validos: " + val_viajes + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + rech_viajes + " (" + porc_rech + "%)");
                        System.out.println("Kilometraje total acumulado: " + suma_km + " km");
                        System.out.println("Promedio distancia: " + prom_gral + " km");
                        System.out.println("Mayor distancia: " + km_mayor + " km (Conductor " + grupo_mayor + ")");
                        System.out.println("Menor distancia: " + km_menor + " km (Conductor " + grupo_menor + ")");
                        System.out.println("Viajes con descanso (>=450 km): " + total_especiales);
                        System.out.println("Distribucion -> Extenso: " + c_extenso + " (" + porc_ext + "%) | Largo/Medio: " + c_largo_medio + " | Corto/Urbano: " + c_corto_urb);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen conductores registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE CONDUCTORES ===");
                        System.out.println("Conductores evaluados: " + cant_conductores);
                        System.out.println("Mayor recorrido promedio: Conductor " + mejor_grupo + " (" + mejor_prom + " km)");
                        System.out.println("Menor recorrido promedio: Conductor " + peor_grupo + " (" + peor_prom + " km)");
                        System.out.println("Diferencia de recorrido: " + diferencia + " km");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_conductores = 0;
                    tot_viajes = 0;
                    val_viajes = 0;
                    rech_viajes = 0;
                    suma_km = 0;
                    System.out.println("Registros de transporte reiniciados correctamente.");
                    break;

                case 5:
                    System.out.println("Finalizando sistema de transporte...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}