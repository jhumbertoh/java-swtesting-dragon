package ejercicios.cbucles;

/*
 * DO WHILE LOOP:
 * Escriba un programa que permita a un usuario ingresar dos números,
 * y luego sume los dos números. El usuario debería poder repetir esta acción hasta
 * que indiquen que han terminado.
 */

import java.util.Scanner;

public class DoWhileSumarNumeros {


    public static void main(String[] args) {


            Scanner scanner = new Scanner(System.in);
            boolean continuar; //true or false

        do {
            System.out.println("Ingresar número 1: ");
            double num1 = scanner.nextDouble();

            System.out.println("Ingresar número 2");
            double num2 = scanner.nextDouble();

            double sum = num1 + num2;

            System.out.println("la suma es " + sum);

            System.out.println("¿Le gustaría continuar? Si(true) o No(false)?");
            continuar = scanner.nextBoolean();
        }while (continuar);

        scanner.close();
    }


}
