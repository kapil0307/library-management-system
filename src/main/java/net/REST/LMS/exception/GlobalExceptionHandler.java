package net.REST.LMS.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler({BookNotFoundException.class, MemberNotFoundException.class,
            BorrowRecordNotFoundException.class})
    public ResponseEntity<ErrorResponse> handleNotFound(RuntimeException exception){

        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(),
                                                exception.getMessage(),
                                                LocalDateTime.now());

        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }



    @ExceptionHandler({BookAlreadyReturnedException.class, NoAvalableCopiesFoundException.class,
                        SameMemberSameBookIssuedException.class})
    public ResponseEntity<ErrorResponse> handleConflict(RuntimeException exception){

        ErrorResponse error = new ErrorResponse(HttpStatus.CONFLICT.value(),
                                                exception.getMessage(),
                                                LocalDateTime.now());

        return new ResponseEntity<>(error,HttpStatus.CONFLICT);
    }

    @ExceptionHandler({MethodArgumentNotValidException.class})
    public ResponseEntity<ValidationErrorResponse> handleValidation(MethodArgumentNotValidException exception){

        Map<String, String> error=new HashMap<String, String>();
        exception.getBindingResult().getFieldErrors()
                .forEach(errors -> error.put(errors.getField(), errors.getDefaultMessage()));

        ValidationErrorResponse response = new ValidationErrorResponse(HttpStatus.BAD_REQUEST.value(),
                                                                    "Validation Failed",
                                                                    error,
                                                                    LocalDateTime.now());


        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler({HttpMessageNotReadableException.class})
    public ResponseEntity<ErrorResponse> handleInvalidJson(HttpMessageNotReadableException exception){
        ErrorResponse error = new ErrorResponse(HttpStatus.BAD_REQUEST.value(),
                                                "Invalid Json Formate",
                                                LocalDateTime.now());
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }

}
