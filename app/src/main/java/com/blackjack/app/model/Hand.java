package com.blackjack.app.model;

import java.util.ArrayList;

public class Hand {
 private ArrayList<Card> hand;
 public Hand() {
     this.hand = new ArrayList<>();
 }

 public void takeCardFromDeck(Deck deck){
     if (hand == null) {
         hand = new ArrayList<>();
     }
     hand.add(deck.getCard());
     hand.add(deck.getCard());
 }

    public ArrayList<Card> getCards() {
        return hand;
    }

    public void setHand(ArrayList<Card> hand) {
        this.hand = hand != null ? hand : new ArrayList<>();
    }
}
