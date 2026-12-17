package com.thinkconstructive.rest_demo.response;

public class ApiResponse<T> {

    private boolean success;
    private T data;
    private ApiError errors;

    public ApiResponse() {
    }

    public ApiResponse(boolean success, T data, ApiError errors) {
        this.success = success;
        this.data = data;
        this.errors = errors;
    }

    public boolean isSuccess() {
        return success;
    }

    public T getData() {
        return data;
    }

    public ApiError getErrors() {
        return errors;
    }
}

