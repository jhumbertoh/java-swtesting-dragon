package ejercicios.farreglos;

public class TicketLoteria {

    public static void main(String[] args) {
        try {
            int[] ticketLot = new int[6];
            ticketLot[0] = 24;
            ticketLot[1] = 34;
            ticketLot[2] = 4;
            ticketLot[3] = 16;
            ticketLot[4] = 9;
            ticketLot[5] = 11;

            System.out.println("El  elemento es: " + ticketLot[5]);
        }
        catch (Exception e){
            System.out.println("Error en la ejecución...");
        }
    }
}
