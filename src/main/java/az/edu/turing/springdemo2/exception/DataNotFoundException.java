package az.edu.turing.springdemo2.exception;

import lombok.Getter;

@Getter
public class DataNotFoundException extends RuntimeException {

    private final String errorCode;
    private final String message;

    public DataNotFoundException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.message = message;
    }
}
