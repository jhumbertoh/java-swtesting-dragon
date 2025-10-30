package ejercicios.cbucles;

import java.util.Scanner;

public class MayorMenorWhile {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, mayor=Integer.MIN_VALUE, menor=Integer.MAX_VALUE;
        while(true){
            System.out.print("Ingresa un número (0 para terminar): ");
            num = sc.nextInt();
            if(num==0) break;
            if(num>mayor) mayor=num;
            if(num<menor) menor=num;
        }
        System.out.println("Mayor: "+mayor+" Menor: "+menor);
        sc.close();
    }
}
