package com.thinkconstructive.rest_demo.response;

public class ApiError {

    private int code;
    private String message;
    private Object details;

    public ApiError(int code, String message, Object details) {
        this.code = code;
        this.message = message;
        this.details = details;
    }

    // Getters and setters
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getDetails() {
        return details;
    }

    public void setDetails(Object details) {
        this.details = details;
    }
}
