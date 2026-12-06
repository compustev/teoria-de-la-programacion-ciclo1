import java.util.Scanner;
public class Ejercicio_647 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Inicializar variables globales y controlar el menu interactivo con Hacer-Mientras.
        //2. En la opcion 1, leer cantidad de vendedores y procesar grupos de 5 ventas con ciclos Para anidados.
        //3. Validar cada venta entre 100 y 5000 dolares con Mientras, contando validos y rechazados.
        //4. Clasificar ventas con Si simple, Si-Sino, Segun y Si anidado, comparando vendedores entre si.
        //5. Permitir consultar el informe comercial, comparacion de vendedores, reinicio o salida controlada.

        int datos_cargados = 0;
        int cant_vendedores = 0;
        int total_reg = 0;
        int validos = 0;
        int rechazados = 0;
        float suma_ventas = 0;
        float venta_mayor = 0;
        float venta_menor = 5001;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 5001;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_estrella = 0;
        int c_media_alta = 0;
        int c_baja = 0;
        int opcion;

        do {
            System.out.println("=== MENU CONTROL DE VENTAS COMERCIALES ===");
            System.out.println("1. Registrar vendedores y ventas");
            System.out.println("2. Consultar informe comercial general");
            System.out.println("3. Consultar comparacion entre vendedores");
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
                    total_reg = 0;
                    validos = 0;
                    rechazados = 0;
                    suma_ventas = 0;
                    venta_mayor = 0;
                    venta_menor = 5001;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 5001;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_estrella = 0;
                    c_media_alta = 0;
                    c_baja = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de vendedores (minimo 1):");
                    cant_vendedores = sc.nextInt();
                    while (cant_vendedores <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_vendedores = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_vendedores; i++) {
                        float ventas_vend = 0;
                        float mayor_grupo = 0;
                        float menor_grupo = 5001;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- VENDEDOR " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese total vendido " + j + " (100 a 5000):");
                            float venta = sc.nextFloat();
                            total_reg = total_reg + 1;

                            while ((venta < 100) || (venta > 5000)) {
                                rechazados = rechazados + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Monto invalido. Ingrese venta entre 100 y 5000:");
                                venta = sc.nextFloat();
                                total_reg = total_reg + 1;
                            }

                            validos = validos + 1;
                            ventas_vend = ventas_vend + venta;
                            suma_ventas = suma_ventas + venta;

                            if (venta > venta_mayor) {
                                venta_mayor = venta;
                                grupo_mayor = i;
                            }
                            if (venta < venta_menor) {
                                venta_menor = venta;
                                grupo_menor = i;
                            }
                            if (venta > mayor_grupo) {
                                mayor_grupo = venta;
                            }
                            if (venta < menor_grupo) {
                                menor_grupo = venta;
                            }

                            if (venta >= 4500) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("Bono extra por venta alta!");
                            }

                            String meta;
                            if (venta >= 1000) {
                                meta = "Meta Cumplida";
                            } else {
                                meta = "Bajo Meta";
                            }

                            int bloque = (int) (venta / 1000);
                            String cat_venta;
                            switch (bloque) {
                                case 5:
                                case 4:
                                    cat_venta = "Venta Estrella";
                                    c_estrella = c_estrella + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_media_alta = c_media_alta + 1;
                                    if ((venta >= 2500) && (i == 1)) {
                                        cat_venta = "Venta Alta (Grupo Lider)";
                                    } else {
                                        if (venta >= 2500) {
                                            cat_venta = "Venta Alta";
                                        } else {
                                            cat_venta = "Venta Media";
                                        }
                                    }
                                    break;
                                default:
                                    c_baja = c_baja + 1;
                                    if (venta >= 500) {
                                        cat_venta = "Venta Regular";
                                    } else {
                                        cat_venta = "Venta Minima";
                                    }
                                    break;
                            }
                            System.out.println("Estado: " + meta + " | Categoria: " + cat_venta);
                        }

                        float prom_vend = ventas_vend / 5;
                        if (prom_vend > mejor_prom) {
                            mejor_prom = prom_vend;
                            mejor_grupo = i;
                        }
                        if (prom_vend < peor_prom) {
                            peor_prom = prom_vend;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL VENDEDOR " + i + " ===");
                        System.out.println("Total vendido: $" + ventas_vend + " | Promedio: $" + prom_vend);
                        System.out.println("Mayor venta: $" + mayor_grupo + " | Menor venta: $" + menor_grupo);
                        System.out.println("Ventas bono: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer vendedor evaluado.");
                        } else {
                            if (prom_vend > prom_anterior) {
                                System.out.println("Comparacion: Supero al vendedor anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual al vendedor anterior.");
                            }
                        }
                        prom_anterior = prom_vend;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (validos == 0)) {
                        System.out.println("No existen ventas registradas. Use la opcion 1.");
                    } else {
                        float prom_ventas = suma_ventas / validos;
                        float porc_val = (validos * 100) / total_reg;
                        float porc_rech = (rechazados * 100) / total_reg;
                        float porc_est = (c_estrella * 100) / validos;

                        String clasif_final;
                        if (prom_ventas >= 3000) {
                            clasif_final = "Equipo Comercial Alto Rendimiento";
                        } else {
                            if (prom_ventas >= 1500) {
                                clasif_final = "Equipo Comercial Estable";
                            } else {
                                clasif_final = "Requiere Estrategia de Ventas";
                            }
                        }

                        System.out.println("=== REPORTE COMERCIAL FINAL ===");
                        System.out.println("Total procesado: " + total_reg);
                        System.out.println("Validos: " + validos + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + rechazados + " (" + porc_rech + "%)");
                        System.out.println("Monto total vendido: $" + suma_ventas);
                        System.out.println("Promedio de ventas: $" + prom_ventas);
                        System.out.println("Mayor venta: $" + venta_mayor + " (Vendedor " + grupo_mayor + ")");
                        System.out.println("Menor venta: $" + venta_menor + " (Vendedor " + grupo_menor + ")");
                        System.out.println("Ventas con bono (>=4500): " + total_especiales);
                        System.out.println("Distribucion -> Estrella: " + c_estrella + " (" + porc_est + "%) | Alta/Media: " + c_media_alta + " | Regular/Minima: " + c_baja);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen vendedores registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE VENDEDORES ===");
                        System.out.println("Vendedores evaluados: " + cant_vendedores);
                        System.out.println("Mejor vendedor: Vendedor " + mejor_grupo + " con promedio $" + mejor_prom);
                        System.out.println("Menor vendedor: Vendedor " + peor_grupo + " con promedio $" + peor_prom);
                        System.out.println("Diferencia comercial: $" + diferencia);
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_vendedores = 0;
                    total_reg = 0;
                    validos = 0;
                    rechazados = 0;
                    suma_ventas = 0;
                    System.out.println("Datos comerciales reiniciados correctamente.");
                    break;

                case 5:
                    System.out.println("Cerrando sistema de control de ventas...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}