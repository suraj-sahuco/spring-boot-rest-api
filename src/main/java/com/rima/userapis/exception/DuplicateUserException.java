package com.rima.userapis.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;


public class DuplicateUserException extends RuntimeException {

    public DuplicateUserException(String message) {
        super(message);
    }
}