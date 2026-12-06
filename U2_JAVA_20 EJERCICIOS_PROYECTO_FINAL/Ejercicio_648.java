import java.util.Scanner;
public class Ejercicio_648 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Controlar el menu interactivo de inventario con Hacer-Mientras.
        //2. Leer cantidad de productos y procesar grupos de 5 registros de stock con ciclos Para anidados.
        //3. Validar con Mientras que el stock este entre 0 y 1000 unidades.
        //4. Clasificar cada registro usando Si simple, Si-Sino, Segun y Si anidado.
        //5. Generar informes parciales, reporte general de bodega, comparacion de productos y reinicio.

        int datos_cargados = 0;
        int cant_productos = 0;
        int total_procesado = 0;
        int reg_validos = 0;
        int reg_rechazados = 0;
        float suma_stock = 0;
        float stock_mayor = -1;
        float stock_menor = 1001;
        int grupo_mayor = 0;
        int grupo_menor = 0;
        int total_especiales = 0;
        float mejor_prom = -1;
        float peor_prom = 1001;
        int mejor_grupo = 0;
        int peor_grupo = 0;
        int c_sobre = 0;
        int c_normal = 0;
        int c_critico = 0;
        int opcion;

        do {
            System.out.println("=== MENU ADMINISTRACION DE INVENTARIO ===");
            System.out.println("1. Registrar productos y stock");
            System.out.println("2. Consultar informe general de inventario");
            System.out.println("3. Consultar comparacion entre productos");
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
                    total_procesado = 0;
                    reg_validos = 0;
                    reg_rechazados = 0;
                    suma_stock = 0;
                    stock_mayor = -1;
                    stock_menor = 1001;
                    grupo_mayor = 0;
                    grupo_menor = 0;
                    total_especiales = 0;
                    mejor_prom = -1;
                    peor_prom = 1001;
                    mejor_grupo = 0;
                    peor_grupo = 0;
                    c_sobre = 0;
                    c_normal = 0;
                    c_critico = 0;
                    float prom_anterior = 0;

                    System.out.println("Ingrese cantidad de productos a procesar (minimo 1):");
                    cant_productos = sc.nextInt();
                    while (cant_productos <= 0) {
                        System.out.println("Cantidad invalida. Ingrese nuevamente:");
                        cant_productos = sc.nextInt();
                    }

                    for (int i = 1; i <= cant_productos; i++) {
                        float acum_prod = 0;
                        float mayor_grupo = -1;
                        float menor_grupo = 1001;
                        int rech_grupo = 0;
                        int esp_grupo = 0;
                        System.out.println("--- PRODUCTO " + i + " ---");

                        for (int j = 1; j <= 5; j++) {
                            System.out.println("Ingrese stock " + j + " (0 a 1000):");
                            float stock = sc.nextFloat();
                            total_procesado = total_procesado + 1;

                            while ((stock < 0) || (stock > 1000)) {
                                reg_rechazados = reg_rechazados + 1;
                                rech_grupo = rech_grupo + 1;
                                System.out.println("Stock invalido. Ingrese valor entre 0 y 1000:");
                                stock = sc.nextFloat();
                                total_procesado = total_procesado + 1;
                            }

                            reg_validos = reg_validos + 1;
                            acum_prod = acum_prod + stock;
                            suma_stock = suma_stock + stock;

                            if (stock > stock_mayor) {
                                stock_mayor = stock;
                                grupo_mayor = i;
                            }
                            if (stock < stock_menor) {
                                stock_menor = stock;
                                grupo_menor = i;
                            }
                            if (stock > mayor_grupo) {
                                mayor_grupo = stock;
                            }
                            if (stock < menor_grupo) {
                                menor_grupo = stock;
                            }

                            if (stock == 0) {
                                esp_grupo = esp_grupo + 1;
                                total_especiales = total_especiales + 1;
                                System.out.println("ALERTA: Producto agotado!");
                            }

                            String disp;
                            if (stock >= 100) {
                                disp = "Disponible";
                            } else {
                                disp = "Reabastecer";
                            }

                            int nivel_inv = (int) (stock / 200);
                            String estado_bodega;
                            switch (nivel_inv) {
                                case 5:
                                case 4:
                                    estado_bodega = "Sobrestock";
                                    c_sobre = c_sobre + 1;
                                    break;
                                case 3:
                                case 2:
                                    c_normal = c_normal + 1;
                                    if ((stock >= 500) && (i == 1)) {
                                        estado_bodega = "Inventario Optimo (Prioritario)";
                                    } else {
                                        if (stock >= 500) {
                                            estado_bodega = "Inventario Optimo";
                                        } else {
                                            estado_bodega = "Inventario Normal";
                                        }
                                    }
                                    break;
                                default:
                                    c_critico = c_critico + 1;
                                    if (stock >= 50) {
                                        estado_bodega = "Stock Bajo";
                                    } else {
                                        estado_bodega = "Stock Critico";
                                    }
                                    break;
                            }
                            System.out.println("Condicion: " + disp + " | Estado: " + estado_bodega);
                        }

                        float prom_prod = acum_prod / 5;
                        if (prom_prod > mejor_prom) {
                            mejor_prom = prom_prod;
                            mejor_grupo = i;
                        }
                        if (prom_prod < peor_prom) {
                            peor_prom = prom_prod;
                            peor_grupo = i;
                        }

                        System.out.println("=== INFORME PARCIAL PRODUCTO " + i + " ===");
                        System.out.println("Total stock: " + acum_prod + " uds | Promedio: " + prom_prod + " uds");
                        System.out.println("Mayor stock: " + mayor_grupo + " | Menor stock: " + menor_grupo);
                        System.out.println("Alertas agotado: " + esp_grupo + " | Rechazados: " + rech_grupo);
                        if (i == 1) {
                            System.out.println("Comparacion: Primer producto registrado.");
                        } else {
                            if (prom_prod > prom_anterior) {
                                System.out.println("Comparacion: Mayor existencia que el producto anterior.");
                            } else {
                                System.out.println("Comparacion: Menor o igual existencia que el producto anterior.");
                            }
                        }
                        prom_anterior = prom_prod;
                    }
                    datos_cargados = 1;
                    break;

                case 2:
                    if ((datos_cargados == 0) || (reg_validos == 0)) {
                        System.out.println("No existen datos de inventario. Registre primero en la opcion 1.");
                    } else {
                        float prom_general = suma_stock / reg_validos;
                        float porc_val = (reg_validos * 100) / total_procesado;
                        float porc_rech = (reg_rechazados * 100) / total_procesado;
                        float porc_opt = (c_normal * 100) / reg_validos;

                        String clasif_final;
                        if (prom_general >= 600) {
                            clasif_final = "Bodega Abastecida";
                        } else {
                            if (prom_general >= 250) {
                                clasif_final = "Abastecimiento Moderado";
                            } else {
                                clasif_final = "Deficit de Inventario";
                            }
                        }

                        System.out.println("=== INFORME DE INVENTARIO ===");
                        System.out.println("Total procesado: " + total_procesado);
                        System.out.println("Validos: " + reg_validos + " (" + porc_val + "%)");
                        System.out.println("Rechazados: " + reg_rechazados + " (" + porc_rech + "%)");
                        System.out.println("Existencia total acumulada: " + suma_stock + " unidades");
                        System.out.println("Promedio general de stock: " + prom_general);
                        System.out.println("Mayor stock: " + stock_mayor + " (Producto " + grupo_mayor + ")");
                        System.out.println("Menor stock: " + stock_menor + " (Producto " + grupo_menor + ")");
                        System.out.println("Registros agotados (0 uds): " + total_especiales);
                        System.out.println("Distribucion -> Sobrestock: " + c_sobre + " | Optimo/Normal: " + c_normal + " (" + porc_opt + "%) | Bajo/Critico: " + c_critico);
                        System.out.println("Clasificacion final: " + clasif_final);
                    }
                    break;

                case 3:
                    if (datos_cargados == 0) {
                        System.out.println("No existen productos registrados para comparar.");
                    } else {
                        float diferencia = mejor_prom - peor_prom;
                        System.out.println("=== COMPARACION ENTRE PRODUCTOS ===");
                        System.out.println("Productos evaluados: " + cant_productos);
                        System.out.println("Producto con mayor stock promedio: Producto " + mejor_grupo + " (" + mejor_prom + " uds)");
                        System.out.println("Producto con menor stock promedio: Producto " + peor_grupo + " (" + peor_prom + " uds)");
                        System.out.println("Diferencia de inventario: " + diferencia + " unidades");
                    }
                    break;

                case 4:
                    datos_cargados = 0;
                    cant_productos = 0;
                    total_procesado = 0;
                    reg_validos = 0;
                    reg_rechazados = 0;
                    suma_stock = 0;
                    System.out.println("Inventario reiniciado correctamente.");
                    break;

                case 5:
                    System.out.println("Saliendo del sistema de inventario...");
                    break;
            }
        } while (opcion != 5);
        sc.close();
    }
}
