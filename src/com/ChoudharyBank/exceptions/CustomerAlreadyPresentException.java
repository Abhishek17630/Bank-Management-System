package com.ChoudharyBank.exceptions;

public class CustomerAlreadyPresentException extends Throwable{
    public CustomerAlreadyPresentException(String message) {
        super(message);
    }
}
