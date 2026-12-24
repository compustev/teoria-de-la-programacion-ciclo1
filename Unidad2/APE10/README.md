# APE 10 - Sistema de ventas de una cafetería

## Descripción
Esta práctica desarrolla un programa en Java para calcular las ventas de una cafetería durante un día. El programa registra los pedidos de varios clientes, calcula el valor de cada compra y obtiene el total recaudado.

## Objetivo
Aplicar estructuras repetitivas y de selección para procesar las compras de varios clientes y calcular el total de ventas.

## Contenido de la carpeta
- **APE10.java:** código fuente del programa.
- **Diagrama_APE10.drawio:** diagrama elaborado para representar el funcionamiento del algoritmo.

## Productos y precios
| Producto | Precio |
|---|---:|
| Café | $1.50 |
| Sándwich | $2.50 |
| Jugo natural | $2.00 |

## Funcionamiento del programa
1. Solicita la cantidad de clientes que se atenderán.
2. Para cada cliente, solicita su nombre.
3. Muestra el menú con los productos y sus precios.
4. Solicita la opción del producto y valida que esté entre 1 y 3.
5. Solicita la cantidad de productos.
6. Calcula el valor que debe pagar el cliente según el producto seleccionado.
7. Acumula el valor de cada compra.
8. Al finalizar, muestra el total recaudado durante el día.

## Estructuras utilizadas
- **for:** repite el proceso de atención según la cantidad de clientes.
- **while:** vuelve a solicitar la opción cuando no está dentro del rango permitido.
- **switch:** selecciona el precio correspondiente al producto elegido.

## Requisitos
- Tener instalado Java JDK.
- Disponer de una terminal o consola de comandos.
- Tener un programa compatible con archivos Draw.io para visualizar el diagrama, si se desea revisarlo.

## Cómo ejecutar
Abrir la terminal dentro de la carpeta `APE10` y ejecutar:

```bash
javac APE10.java
java APE10
```

## Autor
Steven Michael Medina G.

## Asignatura
Teoría de la Programación - Unidad 2.
