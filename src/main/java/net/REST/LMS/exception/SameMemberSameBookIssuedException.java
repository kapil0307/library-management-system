package net.REST.LMS.exception;

public class SameMemberSameBookIssuedException extends RuntimeException{
    public SameMemberSameBookIssuedException(String message){
        super(message);
    }
}
