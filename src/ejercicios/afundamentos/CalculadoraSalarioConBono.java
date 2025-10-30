package ejercicios.afundamentos;

/*
  Todos los vendedores reciben un pago de S/1000 por semana
  Los vendedores que superen las 10 ventas obtienen un bono adicional de S/250.
 */

import java.util.Scanner;

public class CalculadoraSalarioConBono {

    public static void main(String args[]){

        //Inicializar las variables con valores conocidos
        int salario = 1000;
        int bono = 250;
        int cuotaVentas = 10;

        //Obtener el numero de vents del empleado
        System.out.println("¿Cuántas ventas hizo el empleado en esta semana?");
        Scanner scanner = new Scanner(System.in);
        int ventas = scanner.nextInt();
        scanner.close();

        //Comparar quienes superan las ventas
        if(ventas > cuotaVentas){
            salario = salario + bono;
        }

        //Resultado
        System.out.println("El pago del empleado es S/" + salario);
    }

}
