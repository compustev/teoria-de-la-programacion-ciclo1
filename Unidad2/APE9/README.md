# APE 9 - Cálculo de coordenadas geográficas en Java

## Descripción
Esta práctica implementa en Java el algoritmo de procesamiento de coordenadas. El programa recibe una coordenada en formato `(x;y)`, separa sus componentes, calcula la distancia y determina el ángulo y el rumbo.

## Objetivo
Aplicar estructuras repetitivas, condicionales y de selección en Java para procesar datos ingresados por el usuario.

## Contenido de la carpeta
- **APE9.pdf:** reporte técnico de la práctica.
- **APE9.java:** código fuente del programa.

## Funcionamiento del programa
1. Solicita una coordenada en formato `(x;y)) o la palabra `salir`.
2. Recorre el texto y separa los valores X y Y mediante la estructura `for` y `switch`.
3. Valida que el formato tenga un solo separador y que los dos valores estén presentes.
4. Convierte los valores a números.
5. Calcula la distancia respecto al origen y el ángulo en grados.
6. Determina el rumbo utilizando las referencias norte, sur, este y oeste.
7. Muestra el resultado y repite el proceso hasta que el usuario escriba `salir`.

El programa también contempla el punto en el origen y los formatos que no cumplen la estructura esperada.

## Requisitos
- Tener instalado Java JDK.
- Disponer de una terminal o consola de comandos.

## Cómo ejecutar
Abrir la terminal dentro de la carpeta `APE9` y ejecutar:

```bash
javac APE9.java
java APE9
```

## Ejemplo de entrada
```text
(3;4)
salir
```

## Autor
Steven Michael Medina G.

## Asignatura
Teoría de la Programación - Unidad 2.
