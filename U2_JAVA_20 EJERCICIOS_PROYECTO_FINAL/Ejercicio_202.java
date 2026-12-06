import java.util.Scanner;
public class Ejercicio_202 {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Usar Hacer-Mientras para permitir repetir el control bibliografico.
        //2. Leer cantidad de lectores y capturar grupos de 5 registros de libros prestados.
        //3. Validar con Mientras que los libros esten entre 0 y 30.
        //4. Clasificar prestamos con Si simple, Si-Sino, Segun y decisiones anidadas.
        //5. Mostrar resultados por lector y el reporte general de la biblioteca.

        String continuar;
        do {
            int tot_reg = 0;
            int validos = 0;
            int rechazados = 0;
            float suma_libros = 0;
            float max_libros = -1;
            float min_libros = 31;

            System.out.println("Ingrese cantidad de lectores:");
            int cant_lectores = sc.nextInt();

            for (int i = 1; i <= cant_lectores; i++) {
                float libros_lec = 0;
                System.out.println("--- LECTOR " + i + " ---");

                for (int j = 1; j <= 5; j++) {
                    System.out.println("Ingrese libros prestados registro " + j + " (0 a 30):");
                    float libros = sc.nextFloat();
                    tot_reg = tot_reg + 1;

                    while ((libros < 0) || (libros > 30)) {
                        rechazados = rechazados + 1;
                        System.out.println("Cantidad invalida. Ingrese entre 0 y 30 libros:");
                        libros = sc.nextFloat();
                        tot_reg = tot_reg + 1;
                    }

                    validos = validos + 1;
                    libros_lec = libros_lec + libros;
                    suma_libros = suma_libros + libros;

                    if (libros > max_libros) {
                        max_libros = libros;
                    }
                    if (libros < min_libros) {
                        min_libros = libros;
                    }

                    //Condicion simple
                    if (libros == 30) {
                        System.out.println("Lector alcanzo el limite maximo de prestamo!");
                    }

                    //Condicion doble
                    String frecuencia;
                    if (libros >= 5) {
                        frecuencia = "Lector Frecuente";
                    } else {
                        frecuencia = "Lector Ocasional";
                    }

                    //Condicion multiple y anidada
                    int grupo_lib = (int) (libros / 6);
                    String cat_lector;
                    switch (grupo_lib) {
                        case 5:
                        case 4:
                            cat_lector = "Investigador Intensivo";
                            break;
                        case 3:
                        case 2:
                            if (libros >= 15) {
                                cat_lector = "Lector Avanzado";
                            } else {
                                cat_lector = "Lector Regular";
                            }
                            break;
                        default:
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
                System.out.println("Total libros lector " + i + ": " + libros_lec + " | Promedio: " + prom_lec);
            }

            float prom_gral;
            if (validos > 0) {
                prom_gral = suma_libros / validos;
            } else {
                prom_gral = 0;
            }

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
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Promedio general de libros: " + prom_gral);
            System.out.println("Mayor cantidad prestada: " + max_libros);
            System.out.println("Menor cantidad prestada: " + min_libros);
            System.out.println("Clasificacion final: " + clasif_final);

            System.out.println("Desea realizar otro reporte de biblioteca? (S/N):");
            continuar = sc.next();
        } while (continuar.equals("S") || continuar.equals("s"));
        sc.close();
    }
}
