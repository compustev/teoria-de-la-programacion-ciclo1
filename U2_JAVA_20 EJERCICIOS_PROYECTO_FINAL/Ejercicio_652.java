import java.util.Scanner;
public class Ejercicio_652 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para controlar el menu interactivo de biblioteca.
        //2. Leer cantidad de lectores y capturar grupos de 5 prestamos con ciclos Para anidados.
        //3. Validar con Mientras que los libros prestados esten entre 0 y 30.
        //4. Clasificar prestamos con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar resultados por lector, reporte general bibliografico, comparacion y reinicio.

        int datos_cargados = 0;
        int cant_lectores = 0;
        int tot_reg = 0;
        int validos = 0;
        int rechazados = 0;
        float suma_libros = 0;
        float max_libros = -1;
        float min_libros = 31;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 31;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_inv = 0;
        int c_avz_reg = 0;
        int c_ini_sin = 0;
        int opcion;

        do {
            System.out.println("=== MENU GESTION DE BIBLIOTECA ===");
            System.out.println("1. Registrar lectores y prestamos");
            System.out.println("2. Consultar informe general bibliografico");
            System.out.println("3. Consultar comparacion entre lectores");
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
                    validos = 0;
                    rechazados = 0;
                    suma_libros = 0;
                    max_libros = -1;
                    min_libros = 31;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 31;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_inv = 0;
                    c_avz_reg = 0;
                    c_ini_sin = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de lectores (minimo 1):");
                    cant_lectores = sc.nextInt();
                    while (cant_lectores <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_lectores = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_lectores; i++) {
                        float libros_lec = 0;
                        float mayor_grupo = -1;
                        float menor_grupo = 31;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- LECTOR " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese libros prestados registro " + j + " (0 a 30):");
                            float libros = sc.nextFloat();
                            tot_reg = tot_reg + 1;

                            while ((libros < 0) || (libros > 30)) {
                                rechazados = rechazados + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Cantidad invalida. Ingrese entre 0 y 30 libros:");
                                libros = sc.nextFloat();
                                tot_reg = tot_reg + 1;
                            }

                            validos = validos + 1;
                            libros_lec = libros_lec + libros;
                            suma_libros = suma_libros + libros;

                            if (libros > max_libros) {
                                max_libros = libros;
                                grupo_mayor = i;
                            }
                            if (libros < min_libros) {
                                min_libros = libros;
                                grupo_menor = i;
                            }
                            if (libros > mayor_grupo) {
                                mayor_grupo = libros;
                            }
                            if (libros < menor_grupo) {
                                menor_grupo = libros;
                            }

                            if (libros == 30) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("Lector alcanzo el limite maximo de prestamo!");
                            }

                            String frecuencia;
                            if (libros >= 5) {
                                frecuencia = "Lector Frecuente";
                            } else {
                                frecuencia = "Lector Ocasional";
                            }

                            int grupo_lib = (int) (libros / 6);
                            String cat_lector;
                            switch (grupo_lib) {
                                case 5:
                                case 4:
                                    cat_lector = "Investigador Intensivo";
                                    c_inv = c_inv + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_avz_reg = c_avz_reg + 1;
                                    if ((libros >= 15) && (i == 1)) {
                                        cat_lector = "Lector Avanzado (Sala Investigacion)";
                                    } else {
                                        if (libros >= 15) {
                                            cat_lector = "Lector Avanzado";
                                        } else {
                                            cat_lector = "Lector Regular";
                                        }
                                    }
                                    break;
                                default:
                                    c_ini_sin = c_ini_sin + 1;
                                    if (libros >= 1) {
                                        cat_lector = "Lector Inicial";
                                    } else {
                                        cat_lector = "Sin Prestamos";
                                    }
                                    break;
                            }
                            System.out.println("Frecuencia: " + frecuencia + " | Categoria: " + cat_lector);
                        }

                        float prom_lec = libros_lec / 5;
                        if (prom_lec > mejor_prom) {
                            mejor_prom = prom_lec;
                            mejor_grupo = i;
                        }
                        if (prom_lec < peor_prom) {
                            peor_prom = prom_lec;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL LECTOR " + i + " ===");
                        System.out.println("Total libros: " + libros_lec + " | Promedio: " + prom_lec);
                        System.out.println("Mayor prestamo: " + mayor_grupo + " | Menor prestamo: " + menor_grupo);
                        System.out.println("Limites maximos: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer lector registrado.");
                        } else {
                            if (prom_lec > prom_anterior) {
                                System.out.println("Comparacion: Supero el promedio del lector anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual al lector anterior.");
                            }
                        }
                        prom_anterior = prom_lec;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (validos == 0)) {
                        System.out.println("No existen prestamos registrados. Use la opcion 1.");
                    } else {
                        float prom_gral = suma_libros / validos;
                        float porc_val = (validos * 100) / tot_reg;
                        float porc_rech = (rechazados * 100) / tot_reg;
                        float porc_inv = (c_inv * 100) / validos;

                        String clasif_final;
                        if (prom_gral >= 18) {
                            clasif_final = "Demanda Bibliografica Alta";
                        } else {
                            if (prom_gral >= 8) {
                                clasif_final = "Demanda Bibliografica Media";
                            } else {
                                clasif_final = "Demanda Bibliografica Baja";
                            }
                        }

                        System.out.println("=== INFORME DE GESTION DE BIBLIOTECA ===");
                        System.out.println("Total procesado: " + tot_reg);
                        System.out.println("Validos: " + validos + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + rechazados + " (" + porc_rech + "%)");
                        System.out.println("Total de libros prestados: " + suma_libros);
                        System.out.println("Promedio general de libros: " + prom_gral);
                        System.out.println("Mayor cantidad prestada: " + max_libros + " (Lector " + grupo_mayor + ")");
                        System.out.println("Menor cantidad prestada: " + min_libros + " (Lector " + grupo_menor + ")");
                        System.out.println("Prestamos al limite (30 libros): " + total_especiales);
                        System.out.println("Distribucion -> Investigador: " + c_inv + " (" + porc_inv + "%) | Avanzado/Regular: " + c_avz_reg + " | Inicial/Sin: " + c_ini_sin);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen lectores registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE LECTORES ===");
                        System.out.println("Lectores evaluados: " + cant_lectores);
                        System.out.println("Lector mas activo: Lector " + mejor_grupo + " con promedio " + mejor_prom + " libros");
                        System.out.println("Lector menos activo: Lector " + peor_grupo + " con promedio " + peor_prom + " libros");
                        System.out.println("Diferencia de lectura: " + diferencia + " libros");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_lectores = 0;
                    tot_reg = 0;
                    validos = 0;
                    rechazados = 0;
                    suma_libros = 0;
                    System.out.println("Registros bibliograficos reiniciados correctamente.");
                    break;

                case 5:
                    System.out.println("Cerrando sistema de biblioteca...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}