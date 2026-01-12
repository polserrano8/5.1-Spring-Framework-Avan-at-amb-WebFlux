package com.blackjack.app.exceptions;

public class GameFinishedException extends RuntimeException{
    public GameFinishedException(String message){
        super(message);
    }
}
