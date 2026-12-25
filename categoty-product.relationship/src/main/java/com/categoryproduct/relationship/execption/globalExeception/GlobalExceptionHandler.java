package com.categoryproduct.relationship.execption.globalExeception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.categoryproduct.relationship.execption.CategoryNotFound;
import com.categoryproduct.relationship.response.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CategoryNotFound.class)
    public ResponseEntity<ErrorResponse> handlerException(CategoryNotFound e) {

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setError(e.getMessage());
        errorResponse.setStatusCode("CategoryNotfound-233");
        errorResponse.setMessage("Please enter the right Category Name!!");
        errorResponse.setError(e.getMessage());
        errorResponse.setStatusCode("CategoryNotfound-233");
        errorResponse.setMessage("Please enter the right Category Name!!");

        
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(errorResponse);
    }
}