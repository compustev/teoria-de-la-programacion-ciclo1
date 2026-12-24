import java.util.Scanner;
public class APE9 {
    public static void main(String[] args) {

        //DESCRIPCIÓN DE PASOS A SEGUIR:
        //1. Definir la constante simbolica PI.
        //2. Leer la coordenada (x;y) como texto o la palabra salir.
        //3. Recorrer el texto para separar x, y.
        //4. Validar y convertir el texto a numeros.
        //5. Calcular la distancia (geox) y el angulo.
        //6. Determinar el rumbo (geoy).
        //7. Mostrar el resultado y repetir hasta que el usuario escriba salir.

        //Definicion de constantes simbolicas
        final double PI = 3.1416;

        Scanner sc = new Scanner(System.in);
        String coordenada;

        //Estructura repetitiva
        do {
            System.out.print("Ingrese la coordenada (x;y) o salir: ");
            coordenada = sc.nextLine();

            if (!coordenada.equals("salir")) {

                //Separar x, y recorriendo el texto
                String valorx = "";
                String valory = "";
                int separadores = 0;

                for (int i = 0; i <= coordenada.length() - 1; i++) {
                    switch (coordenada.charAt(i)) {
                        case '(':
                        case ')':
                        case ' ':
                            //No se guardan
                            break;
                        case ';':
                            separadores = separadores + 1;
                            break;
                        default:
                            char caracter = coordenada.charAt(i);
                            if (caracter == ',') {
                                caracter = '.';
                            }
                            if (separadores == 0) {
                                valorx = valorx + caracter;
                            } else {
                                valory = valory + caracter;
                            }
                            break;
                    }
                }

                //Validacion
                if ((separadores == 1) && (!valorx.equals("")) && (!valory.equals(""))) {
                    double numerox = Double.parseDouble(valorx);
                    double numeroy = Double.parseDouble(valory);

                    //Calculo de la distancia
                    double geox = Math.pow(numerox * numerox + numeroy * numeroy, 0.5);

                    if (geox == 0) {
                        System.out.println("El punto esta en el origen, no tiene rumbo");
                    } else {

                        //Calculo del angulo en grados
                        double angulo;
                        if (numeroy == 0) {
                            angulo = 90;
                        } else {
                            if (numerox == 0) {
                                angulo = 0;
                            } else {
                                angulo = Math.atan(numerox / numeroy) * 180 / PI;
                            }
                        }
                        if (angulo < 0) {
                            angulo = angulo * -1;
                        }

                        //Determinar el rumbo
                        String vertical;
                        if (numeroy >= 0) {
                            vertical = "N";
                        } else {
                            vertical = "S";
                        }
                        String horizontal;
                        if (numerox >= 0) {
                            horizontal = "E";
                        } else {
                            horizontal = "O";
                        }
                        String geoy = vertical + " " + angulo + "° " + horizontal;

                        //Mostrar el resultado
                        System.out.println("La coordenada geografica es (" + geox + "; " + geoy + ")");
                    }

                } else {
                    System.out.println("Formato no valido, use (x;y)");
                }

            }
        } while (!coordenada.equals("salir"));

        System.out.println("Programa finalizado");
        sc.close();
    }
}