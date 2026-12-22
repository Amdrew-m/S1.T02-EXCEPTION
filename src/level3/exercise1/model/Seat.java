package level3.exercise1.model;
import java.util.Objects;

public class Seat {

    private final  int row;
    private final int seat;
    private final String personName;

    public Seat(int row, int seat, String personName){
        this.row = row;
        this.seat = seat;
        this.personName = personName;

    }


    public int getRow(){
        return row;
    }
    public int getSeat(){
        return seat;
    }
    public  String getPersonName(){
        return personName;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return  true ;
        if (!(o instanceof Seat other)) return false;
        return  row == other.row && seat == other.seat;

    }


    @Override
    public  String toString(){
        return "Seat [row: " + row +  ", Seat: " + seat + "] -> Reserved by: " + personName;

    }

    @Override
    public int hashCode(){
        return Objects.hash(row, seat);
    }

}
