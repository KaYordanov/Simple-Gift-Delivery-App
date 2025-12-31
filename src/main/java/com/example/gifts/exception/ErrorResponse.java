package com.example.gifts.exception;

import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;

public class ErrorResponse {
    private HttpStatus status;
    private LocalDateTime dateTime;
    private String message;

    public ErrorResponse() {
    }

    public ErrorResponse(HttpStatus status, LocalDateTime dateTime, String message) {
        this.status = status;
        this.dateTime = dateTime;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
