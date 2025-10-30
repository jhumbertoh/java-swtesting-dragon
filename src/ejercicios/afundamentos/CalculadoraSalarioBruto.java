package ejercicios.afundamentos;

import java.util.Scanner;

public class CalculadoraSalarioBruto {

    public static void main(String[] args){

        //1. Obtener el número de horas trabajadas
        System.out.println("Ingresar el numero de horas que el empleado ha trabajado.");
        Scanner scanner = new Scanner(System.in);
        int horas  =scanner.nextInt();

        //2. Obtener la tarifa de pago por hora
        System.out.println("Ingrese la tarifa de pago por hora.");
        double tarifa = scanner.nextDouble();
        scanner.close();

        //3. Multiplicar las horas por la tarifa
        double salarioBruto = calcularSalarioBruto(horas, tarifa);

        //4. Mostrar resultado
        System.out.println("El salario bruto del empleado es: " + salarioBruto);
    }

    public static double calcularSalarioBruto(Integer horas, Double tarifa){
        return  horas * tarifa;
    }
}