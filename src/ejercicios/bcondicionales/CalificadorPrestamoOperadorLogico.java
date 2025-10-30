package ejercicios.bcondicionales;

import java.util.Scanner;

/*
 * LOGICAL OPERATORS:
 * Para calificar para un préstamo, una persona debe ganar al menos S/3,000
 * y haber trabajado en su trabajo actual durante al menos 2 años.
*/
public class CalificadorPrestamoOperadorLogico {

    public static void main(String args[]){

        //Inicializar valores
        int requiredSalary = 3000;
        int requiredYearsEmployed = 2;

        //Obtener el salario
        System.out.println("Ingresar su salario:");
        Scanner scanner = new Scanner(System.in);
        double salary = scanner.nextDouble();

        System.out.println("Ingresar el número de años con su empleador actual:");
        double years = scanner.nextDouble();

        scanner.close();

        //Tomar una decisión
        if(salary >= requiredSalary && years >= requiredYearsEmployed){
            System.out.println("¡Felicitaciones! Usted ha calificado para el préstamo.");
        }
        else{
            System.out.println("¡Lo sentimos!, debes ganar al menos S/"
                    + requiredSalary + " para calificar para el préstamo");
        }
    }
}