package level3.exercise1.services;

import level3.exercise1.excepciones.InvalidPersonNameException;
import level3.exercise1.excepciones.InvalidSeatException;
import level3.exercise1.excepciones.SeatAlreadyEmptyException;
import level3.exercise1.excepciones.SeatAlreadyTakenException;
import level3.exercise1.model.Seat;

import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private  int totalRows;
    private int seatsPerRow;
    private List<Seat> seats = new ArrayList<>();

    public ReservationService(int totalRows, int seatsPerRow){
        this.totalRows = totalRows;
        this.seatsPerRow = seatsPerRow;

    }

    private void validateSeatPosition(int row, int seat){
        if (row < 1 || row > totalRows)throw new InvalidSeatException("La fila no existe");
        if (seat < 1 || seat > seatsPerRow)throw  new InvalidSeatException("La butaca no existe");
    }

    private void validatePersonName(String name){
        if (name.isBlank()) throw new InvalidPersonNameException("El nombre no puede estar vacio");
        if (name.matches(".*\\d.*")) throw new InvalidPersonNameException("El nombre no puede contener numeros ");
    }


    public void reserveSeat(int row, int seat, String name){
        validateSeatPosition(row,seat);
        validatePersonName(name);
        Seat newSeat = new Seat(row,seat,name);
        if (seats.contains(newSeat))throw new SeatAlreadyTakenException("La butaca ya esta ocupada");
        seats.add(newSeat);
    }

    public void cancelSeat(int row, int seat){
        validateSeatPosition(row, seat);
        Seat seatToCancel = new Seat(row,seat,"");
        if (!seats.contains(seatToCancel))throw new SeatAlreadyEmptyException("La butaca no esta reservada");
        seats.remove(seatToCancel);
    }

    public void cancelAllByPerson(String name){
        validatePersonName(name);
        List<Seat>toRemove = new ArrayList<>();
            for( Seat s : seats){
                if (s.getPersonName().equals(name)){
                    toRemove.add(s);
                }
            }
            seats.removeAll(toRemove);

    }

    public  List<Seat> getAllSeats(){
        return seats;
    }

    public List<Seat>getSeatsByPerson(String name){
        List<Seat> result = new ArrayList<>();

        for( Seat s : seats){
            if (s.getPersonName().equals(name)){
                result.add(s);
            }
        }
        return result;

    }

}
