package ejercicios.bcondicionales;

import java.util.Scanner;

public class ResultadoGradoMensaje {

    public static void main(String args[]){

        //Obtener el grado
        System.out.println("Ingresar el grado:");
        Scanner scanner = new Scanner(System.in);
        String grade = scanner.next();
        scanner.close();


        String message;

        switch (grade.toUpperCase()){
            case "A":
                message = "¡Excelente trabajo!, su puntaje es más de 90";
                break;
            case "B":
                message = "¡Gran trabajo!, su puntaje es menor a 90 y mayor a 80";
                break;
            case "C":
                message = "¡Buen trabajo!, su puntaje es menor a 80 y mayor a 70";
                break;
            case "D":
                message = "¡Necesitas trabajar más!, su puntaje es menor a 70";
                break;
            case "E":
                message = "¡No!, su puntaje es menor a 60";
                break;
            default:
                message = "¡Error!, grado inválido";
                break;

        }

        System.out.println(message);
    }
}