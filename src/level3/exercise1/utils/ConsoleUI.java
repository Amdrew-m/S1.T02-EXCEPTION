package level3.exercise1.utils;

import level2.exercise1.ConsoleReader;
import level3.exercise1.model.Seat;
import level3.exercise1.services.ReservationService;

import java.util.List;
public class ConsoleUI {

    private final ReservationService service;


    public ConsoleUI(ReservationService service){

        this.service = service;
    }

    private void showAllSeats(){
        List<Seat> seats = service.getAllSeats();
        if (seats.isEmpty()){
            System.out.println("No hay butacas reservadas");
        }else {
            for (Seat s : seats){
                System.out.println(s.toString());
            }
        }
    }


    private void showSeatsByPerson(){
        String name = ConsoleReader.readString("Nombre de la persona: ");

        List<Seat>  seatPerson = service.getSeatsByPerson(name);
        if (seatPerson.isEmpty()){
            System.out.println("Esta persona no tiene reservas");
        }else {
            for (Seat s : seatPerson){
                System.out.println(s.toString());
            }
        }
    }

    private void reserveSeat(){
        int row = ConsoleReader.readInt("Fila: ");
        int seat = ConsoleReader.readInt("Butaca: ");
        String name = ConsoleReader.readString("Nombre: ");
        service.reserveSeat(row,seat,name);
        System.out.println("Reserva realizada");
    }

    private void cancelSeat(){
        int row = ConsoleReader.readInt("Fila: ");
        int seat = ConsoleReader.readInt("Butaca: ");
        service.cancelSeat(row,seat);
        System.out.println("Reserva anulada");
    }

    private void cancelAllByPerson(){
        String name = ConsoleReader.readString("Nombre: ");
        service.cancelAllByPerson(name);
        System.out.println("Reservas de " + name + " anuladas");
    }


    public void start(){
        int option = -1;
        while (option != 0){

            System.out.println("1.- Mostrar todas las butacas reservadas.");
            System.out.println("2.- Mostrar las butacas reservadas por una persona.");
            System.out.println("3.- Reservar una butaca.");
            System.out.println("4.- Anular la reserva de una butaca.");
            System.out.println("5.- Anular todas las reservas de una persona.");
            System.out.println("0.- Salir.");
            option = ConsoleReader.readInt("Elige una opcion: ");
            try {

                switch (option) {

                    case 1 -> showAllSeats();
                    case 2 -> showSeatsByPerson();
                    case 3 -> reserveSeat();
                    case 4 -> cancelSeat();
                    case 5 -> cancelAllByPerson();
                    case 0 -> System.out.println("¡Hasta pronto!");
                    default -> System.out.println("Opcion no valida");
                }
            }catch (RuntimeException e){ System.out.println("Error: " + e.getMessage());}

        }

    }

}
