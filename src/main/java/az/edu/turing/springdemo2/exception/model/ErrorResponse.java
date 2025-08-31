package az.edu.turing.springdemo2.exception.model;

import java.util.List;
import java.util.Map;
import lombok.Data;

@Data
public class ErrorResponse {

    private String errorCode;
    private String message;
    private Map<String, List<String>> validationErrors;

    public ErrorResponse(String errorCode, String message) {
        this.errorCode = errorCode;
        this.message = message;
    }


    public ErrorResponse(String errorCode, String message, Map<String, List<String>> validationErrors) {
        this.errorCode = errorCode;
        this.message = message;
        this.validationErrors = validationErrors;
    }
}
