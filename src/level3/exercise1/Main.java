package level3.exercise1;

import level2.exercise1.ConsoleReader;
import level3.exercise1.services.ReservationService;
import level3.exercise1.utils.ConsoleUI;

public class Main {
    public static void main(String[] args) {

    int rows = ConsoleReader.readInt("Seleccione el numero de filas: ");
    int seats =ConsoleReader.readInt("Seleccione el numero de butacas por fila: ");
    ReservationService service = new ReservationService(rows,seats);
    ConsoleUI ui = new ConsoleUI(service);
    ui.start();


    }


}
