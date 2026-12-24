# APE 8 - Primera fase: análisis y diseño del cálculo de coordenadas

## Descripción
Esta práctica corresponde a la primera fase del trabajo de procesamiento de coordenadas. En esta etapa se plantea mediante pseudocódigo una solución que recibe coordenadas en formato `(x;y)`, separa sus valores y calcula la distancia, el ángulo y el rumbo. La codificación en Java se desarrolla en la APE 9.

## Objetivo
Diseñar un algoritmo que procese coordenadas ingresadas como texto, valide su formato y obtenga la información correspondiente.

## Contenido de la carpeta
- **APE_8.pdf:** documento de la primera fase de la práctica.
- **Algoritmo_APE8.txt:** pseudocódigo que describe el procedimiento para procesar las coordenadas.

## Desarrollo del algoritmo
1. Solicita una coordenada en formato `(x;y)` o la palabra `salir`.
2. Recorre el texto para separar los valores de X y Y.
3. Comprueba que exista un único separador y que ambos valores estén presentes.
4. Convierte los valores a números.
5. Calcula la distancia respecto al origen.
6. Calcula el ángulo y determina el rumbo según los signos de las coordenadas.
7. Muestra el resultado y repite el proceso hasta que se ingrese `salir`.

Si el punto corresponde al origen, informa que no tiene rumbo. Si el formato no es válido, muestra un mensaje de error.

## Relación con la APE 9
La APE 8 contiene el análisis y diseño mediante pseudocódigo. En la **APE 9** se desarrolla la siguiente fase, que consiste en implementar el algoritmo en Java.

## Herramientas utilizadas
- Bloc de notas para elaborar el pseudocódigo.
- Microsoft Word para el documento de la práctica.
- Lector de PDF.

## Autor
Steven Michael Medina G.

## Asignatura
Teoría de la Programación - Unidad 2.
