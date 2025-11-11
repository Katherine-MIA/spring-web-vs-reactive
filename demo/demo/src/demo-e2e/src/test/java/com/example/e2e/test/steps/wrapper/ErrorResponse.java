package com.example.e2e.test.steps.wrapper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private int statusCode;
    private String status;
    private String timestamp;
    private String message;
    private String debugMessage;
    private String subErrors;

    public int getStatusCode() {
        return statusCode;
    }

    public String getMessage() {
        return message;
    }

    public String getDebugMessage() {
        return debugMessage;
    }

    public String getSubErrors() {
        return subErrors;
    }

    public String getStatus() {
        return status;
    }

    public String getTimestamp(){
        return timestamp;
    }

}
