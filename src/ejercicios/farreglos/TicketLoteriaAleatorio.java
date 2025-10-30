package ejercicios.farreglos;

import java.util.Random;

public class TicketLoteriaAleatorio {

    private static final int LONGITUD = 6;
    private static final int MAXIMO_NUMERO_TICKET = 69;

    public static void main(String[] args) {

        int[] ticket = generarNumeros();
        imprimirTicket(ticket);
    }

    public static int[] generarNumeros(){

        int[] ticketLoteria = new int[LONGITUD];
        Random random = new Random();

        for (int i=0; i<LONGITUD; i++){
            ticketLoteria[i] = random.nextInt(MAXIMO_NUMERO_TICKET) + 1;
        }
        return ticketLoteria;

    }

    public static void imprimirTicket(int ticket[]){
        for(int i=0; i<ticket.length; i++){
            System.out.print(ticket[i]+ " | ");
        }
    }

}
