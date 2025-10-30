package ejercicios.bcondicionales;

import java.util.Scanner;

/*
 * NESTED IFS:
 * Para calificar para un préstamo, una persona debe ganar al menos S/3000
 * y debe estar trabajando en su trabajo actual durante al menos 2 años.
 */
public class CalificadorPrestamo {

    public static void main(String args[]) {

        //Inicializar valores conocidos
        int requiredSalary = 3000;
        int requiredYearsEmployed = 2;

        //Obtener Valores
        System.out.println("Ingresar su salario:");
        Scanner scanner = new Scanner(System.in);
        double salary = scanner.nextDouble();

        System.out.println("Ingresar el numero de años con su empleador actual:");
        double years = scanner.nextDouble();

        scanner.close();

        //Tomar decisión
        if (salary >= requiredSalary) {
            if (years >= requiredYearsEmployed) {
                System.out.println("¡Felicitaciones! Usted ha calificado para el préstamo.");
            } else {
                System.out.println("Lo sentimos, debes haber trabajado en tu trabajo actual "
                        + requiredYearsEmployed + " años.");
            }
        } else {
            System.out.println("Lo sentimos, debes ganar al menos S/"
                    + requiredSalary + " para calificar para el préstamo");
        }

    }
}