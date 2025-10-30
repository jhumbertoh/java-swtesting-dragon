package ejercicios.bcondicionales;

/*
    *IF - ELSE-IF
    * Mostrar el grado de un estudiante en función a su puntaje
    * en la prueba
    * Si el puntaje es menor a 60 mostramos la letra E
    * Si el puntaje es menor a 70 mostramos D
    * Si el puntaje nes menor a 80 mostramos C
    * Si el puntaje es menor a 90 mostramos B
    * Si no se cumple ninguna condicion mostramos la letra A
 */

import java.util.Scanner;

public class ResultadoGrado {

    public static void main (String args[] ){

        //Otener el resultado por pantalla
        System.out.println("Ingresar el puntaje de la prueba");
        Scanner scanner =  new Scanner(System.in);
        double puntaje = scanner.nextDouble();
        scanner.close();

        //Determinar el grado
        char grado;

        if(puntaje < 60){
            grado = 'E';
        }
        else if (puntaje < 70){
            grado = 'D';
        }
        else if (puntaje < 80){
            grado = 'C';
        }
        else if (puntaje < 90){
            grado= 'B';
        }
        else{
            grado = 'A';
        }

        System.out.println("Su grado es: " +grado);

    }

}
