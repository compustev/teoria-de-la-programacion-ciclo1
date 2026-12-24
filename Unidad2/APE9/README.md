# APE 9 - Segunda fase: codificación del cálculo de coordenadas en Java

## Descripción
Esta práctica corresponde a la segunda fase del trabajo iniciado en la APE 8. Consiste en implementar en Java el algoritmo diseñado para procesar coordenadas en formato `(x;y)`, calcular la distancia respecto al origen y determinar el ángulo y el rumbo.

## Objetivo
Llevar a código Java el algoritmo planteado en la APE 8, aplicando estructuras repetitivas, condicionales y de selección.

## Contenido de la carpeta
- **APE9.pdf:** documento correspondiente a esta fase de la práctica.
- **APE9.java:** código fuente del programa.

## Funcionamiento del programa
1. Solicita una coordenada en formato `(x;y)` o la palabra `salir`.
2. Recorre el texto y separa los valores X y Y mediante las estructuras `for` y `switch`.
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

## Relación con la APE 8
La APE 8 contiene el análisis y pseudocódigo; esta APE 9 presenta la implementación en Java de esa solución.

## Autor
Steven Michael Medina G.

## Asignatura
Teoría de la Programación - Unidad 2.
