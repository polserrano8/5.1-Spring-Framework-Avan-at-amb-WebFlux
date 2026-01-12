package com.blackjack.app.service;

import com.blackjack.app.model.Card;
import com.blackjack.app.model.Hand;


public interface HandService{
    void addCardToHand(Hand hand, Card card);
    int calculatePoints(Hand hand);
    boolean isToMuch(Hand hand);
    void removeHand(Hand hand);
}
