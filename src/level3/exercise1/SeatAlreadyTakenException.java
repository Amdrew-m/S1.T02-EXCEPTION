package level3.exercise1;

import javax.management.remote.SubjectDelegationPermission;

public class SeatAlreadyTakenException  extends  RuntimeException{

    public SeatAlreadyTakenException(String message){
        super(message);

    }



}
