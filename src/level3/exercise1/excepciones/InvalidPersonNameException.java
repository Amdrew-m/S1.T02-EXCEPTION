package level3.exercise1.excepciones;

public class InvalidPersonNameException extends RuntimeException{
    public InvalidPersonNameException(String message){
        super(message);
    }

}
