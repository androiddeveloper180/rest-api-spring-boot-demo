package com.thinkconstructive.rest_demo.exception;

import com.thinkconstructive.rest_demo.response.ApiError;
import com.thinkconstructive.rest_demo.response.ApiResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class CloudVendorExceptionHandler {

    // 404 - Vendor not found
    @ExceptionHandler(CloudVendorNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFoundException(
            CloudVendorNotFoundException exception) {
        Map<String, String> errorDetails = new HashMap<>();
        errorDetails.put("Details",exception.getMessage());

        ApiError error = new ApiError(
                404,
                "Record not found",
                errorDetails
        );

        ApiResponse<Object> response = new ApiResponse<>(
                false,
                null,
                error
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    // 400 - Validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(
            MethodArgumentNotValidException exception) {

        Map<String, String> errorDetails = new HashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errorDetails.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );
        ApiError error = new ApiError(
                400,
                "Invalid request body",
                errorDetails
        );

        ApiResponse<Object> response = new ApiResponse<>(
                false,
                null,
                error
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    // 400 - Invalid JSON request
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidJsonException(
            HttpMessageNotReadableException exception) {

        Map<String, String> errorDetails = new HashMap<>();

        errorDetails.put("requestBody", "Invalid JSON format or missing required fields");

        ApiError error = new ApiError(
                400,
                "Invalid request body",
                errorDetails
        );

        ApiResponse<Object> response = new ApiResponse<>(
                false,
                null,
                error
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    // 409 - Database constraint violation
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrityException(
            DataIntegrityViolationException exception) {

        ApiError error = new ApiError(
                409,
                "Invalid request body",
                "Database constraint violation"
        );
        ApiResponse<Object> response = new ApiResponse<>(
                false,
                null,
                null
        );

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(response);
    }

    // 500 - Any unexpected exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGlobalException(
            Exception exception) {

        // Log the actual exception on the server.
        // Do not expose internal exception details to API clients.

        ApiError error = new ApiError(
                500,
                "Unknow error",
                "An unexpected error occurred"
        );

        ApiResponse<Object> response = new ApiResponse<>(
                false,
                null,
                error
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }
}
