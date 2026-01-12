package com.blackjack.app.exceptions;

public class EmptyFieldException extends IllegalArgumentException{
    public EmptyFieldException(String message) {
        super(message);
    }
}
