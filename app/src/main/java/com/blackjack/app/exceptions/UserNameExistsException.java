package com.blackjack.app.exceptions;

public class UserNameExistsException extends IllegalArgumentException {
    public UserNameExistsException(String message) {
        super(message); }
}
