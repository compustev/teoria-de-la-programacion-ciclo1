# APE 7 - Segunda fase: codificación del cálculo de notas en Java

## Descripción
Esta práctica corresponde a la segunda fase del trabajo iniciado en la APE 6. Consiste en llevar a código Java el algoritmo diseñado anteriormente para calcular la nota final de un estudiante y determinar su rendimiento académico.

## Objetivo
Implementar en Java la solución planteada en la APE 6, utilizando estructuras condicionales para validar y procesar las notas.

## Contenido de la carpeta
- **APE.7.pdf:** documento correspondiente a esta fase de la práctica.
- **APE7.Java:** código fuente del programa.

## Funcionamiento del programa
1. Solicita la nota individual, la nota del trabajo grupal y la nota de la evaluación final.
2. Valida que cada nota esté entre 0 y 10.
3. Calcula la nota final utilizando los pesos de 30 %, 30 % y 40 %.
4. Clasifica el rendimiento: Excelente, Muy bueno, Bueno, Regular o Deficiente.
5. Indica si el estudiante está Aprobado o Reprobado.
6. Muestra mensajes adicionales según el resultado.

Si alguna nota está fuera del rango permitido, muestra un mensaje indicando que las notas no son válidas.

## Estructuras utilizadas
- **if:** permite evaluar las condiciones y validar las notas.
- **if - else if - else:** permite clasificar el rendimiento académico.
- **Constantes:** almacenan los porcentajes y la nota mínima de aprobación.

## Requisitos
- Tener instalado Java JDK.
- Disponer de una terminal o consola de comandos.

## Cómo ejecutar
Abrir la terminal dentro de la carpeta `APE7` y ejecutar:

```bash
javac APE7.Java
java APE7
```

## Relación con la APE 6
La APE 6 presenta el análisis y pseudocódigo; esta APE 7 contiene la implementación en Java de esa solución.

## Autor
Steven Michael Medina G.

## Asignatura
Teoría de la Programación - Unidad 2.
