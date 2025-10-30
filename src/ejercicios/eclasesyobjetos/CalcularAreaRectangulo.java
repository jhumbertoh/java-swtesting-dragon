package ejercicios.eclasesyobjetos;

public class CalcularAreaRectangulo {

    public static void main(String[] args) {

        /* **RECTANGULO 1** */
        //Crear instancia de Rectangulo 1
        Rectangulo rectangulo1 = new Rectangulo();
        rectangulo1.setAncho(25);
        rectangulo1.setLargo(50);

        double areaRectangulo1 = rectangulo1.calcularArea();
        double perimetroRectangulo1 = rectangulo1.calcularPerimetro();

        System.out.println("El Area del rectangulo 1 es: " +areaRectangulo1);
        System.out.println("El Perimetro del rectangulo 1 es " +perimetroRectangulo1);





    }

}
