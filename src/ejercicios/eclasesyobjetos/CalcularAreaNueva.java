package ejercicios.eclasesyobjetos;
/*
    Escribamos una clase “CalcularAreaNueva” que calcule el area
    de un baño y una cocina y muestre en pantalla el area total de las habitaciones.
    La Clase debe tener un método que me devuelva un rectangulo
    y otro método que calcule el area total del baño y cocina este método debe
    recibir como parámetro dos rectangulos.

 */

import java.util.Scanner;

public class CalcularAreaNueva {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        CalcularAreaNueva areaNueva = new CalcularAreaNueva();

        Rectangulo cocina = areaNueva.getRectangulo("cocina");
        Rectangulo banio = areaNueva.getRectangulo("baño");

        double areaTotal = areaNueva.calcularAreaTotal(cocina, banio);

        System.out.println("El area total es: "+areaTotal);

        scanner.close();

    }

    public Rectangulo getRectangulo(String descripcion){

        System.out.println("Ingrese el largo del " +descripcion);
        double largo = scanner.nextDouble();

        System.out.println("Ingrese el ancho del " +descripcion);
        double ancho = scanner.nextDouble();

        /*Rectangulo rectangulo = new Rectangulo();
        rectangulo.setAncho(20);
        rectangulo.setLargo(10);*/

        return new Rectangulo(largo, ancho);
    }

    public double calcularAreaTotal(Rectangulo rectangulo1, Rectangulo rectangulo2){
        double areaTotal = rectangulo1.calcularArea() + rectangulo2.calcularArea();
        return areaTotal;
    }

}
