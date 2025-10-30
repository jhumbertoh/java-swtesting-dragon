package ejercicios.bcondicionales;

import java.util.Scanner;

public class CambioPorUnJuegoSol {


    public static void main(String[] args) {

        double unCentimo = 0.01;
        double cincoCentimo = 0.05;
        double diezCentimo = 0.10;
        double veinteCincoCentimo = 0.25;
        int sol = 1;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido a 'Cambio por un Sol'!" +
                "Su meta es ingresar suficiente cambio para hacer exactamente S/1.00");

        System.out.println("Ingresar sus monedas de un céntimo: ");
        int numMonedasUnCentimo = scanner.nextInt();

        System.out.println("Ingresar sus monedas de cinco céntimos: ");
        int numMonedasCincoCentimo = scanner.nextInt();

        System.out.println("Ingresar sus monedas de diez céntimos: ");
        int numMonedasDiezCentimo = scanner.nextInt();

        System.out.println("Ingresar sus monedas de 25 céntimos: ");
        int numMonedasVeinteCincoCentimo = scanner.nextInt();

        scanner.close();

        double total = numMonedasUnCentimo*unCentimo + numMonedasCincoCentimo*cincoCentimo +
                numMonedasDiezCentimo*diezCentimo + numMonedasVeinteCincoCentimo*veinteCincoCentimo;

        if (total < sol){
            double montoFaltante = sol - total;
            System.out.println("Lo siento, perdiste! Te falta " +String.format("%.2f",montoFaltante) + " céntimos.");
        }
        else if (total > sol){
            double montoExcedido = total - sol;
            System.out.println("Lo siento, perdiste! Te excediste " +String.format("%.2f",montoExcedido)+ " céntimos.");
        }
        else{
            System.out.println("Muy bien! ¡Es exactamente S/1.00 ! ¡Ganaste!!!" );
        }
    }


}
