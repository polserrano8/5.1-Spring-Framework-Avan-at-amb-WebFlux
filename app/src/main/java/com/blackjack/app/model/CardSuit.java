package com.blackjack.app.model;

public enum CardSuit {
    CLUB("Clubs"),
    DIAMOND("Diamonds"),
    HEART("Hearts"),
    SPADE("Spades");
    String suitName;

    CardSuit(String suitName){
        this.suitName = suitName;
    }

    @Override
    public String toString() {
        return "CardSuit{" +
                "suitName='" + suitName + '\'' +
                "} " + super.toString();
    }
}