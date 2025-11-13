package com.bank.authorization.exceptions;

public class CustomValidException extends RuntimeException{

    public CustomValidException(Throwable cause) {
        super(cause);
    }

    public CustomValidException(String message) {
        super(message);
    }
}
