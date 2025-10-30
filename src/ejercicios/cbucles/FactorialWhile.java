package ejercicios.cbucles;

import java.util.Scanner;

public class FactorialWhile {

    public static void main(String[] args) {

        System.out.println("Ingresa el número a calcular: ");
        Scanner sc = new Scanner(System.in);
        int numero = sc.nextInt();

        //4! = 1*2*3*4 ; 5! = 1*2*3*4*5

        int factorial = 1; //factorial se inicializa a 1
        int i = 1; // el valor inicial de i es 1

        while (i <= numero){
            factorial = factorial*i;
            i = i +1;
        }
        //Factorial 4
        //1era iteración: factorial = 1 ; i= 2
        //2da: factorial = 2 ; i= 3
        //3ra: factorial = 6 ; i=4
        //4ra: factorial= 24 ; i= 5


        System.out.println("El factorial de "+numero+ " es " + factorial);
    }
}
