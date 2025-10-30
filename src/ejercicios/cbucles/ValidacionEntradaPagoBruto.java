package ejercicios.cbucles;

import java.util.Scanner;

/*
  * WHILE LOOP:
  * Cada empleado de la tienda gana S/ 15 por hora. Escribe un programa que permita al empleado
  * para ingresar la cantidad de horas trabajadas por semana. No permita horas extra.
 */
public class ValidacionEntradaPagoBruto {

    public static void main(String args[]){

        //Inicializando las variables
        int rate = 15;
        int maxHours = 40;


        //Obtener entrada para variables desconocidas
        System.out.println("¿Cuántas horas trabajaste esta semana?");
        Scanner scanner = new Scanner(System.in);
        double hoursWorked = scanner.nextDouble();

        //Validar entrada
        while(hoursWorked > maxHours || hoursWorked < 1){
            System.out.println("Entrada invalida. Sus horas deben estar entre 1 y 40. Inténtelo nuevamente.");
            hoursWorked = scanner.nextDouble();
        }

        scanner.close();

        //Calcular pago bruto
        double gross = rate * hoursWorked;
        System.out.println("Pago bruto: S/" + gross);



    }


}
