package com.blackjack.app.service;

import com.blackjack.app.model.Card;
import com.blackjack.app.model.CardValue;
import com.blackjack.app.model.Hand;
import org.springframework.stereotype.Service;

@Service
public class HandServiceImpl implements HandService{

    @Override
    public void addCardToHand(Hand hand, Card card) {
        hand.getCards().add(card);
    }

    @Override
    public int calculatePoints(Hand hand) {
        int total = 0;
        int aces = 0;

        for(Card card : hand.getCards()){
            CardValue cardValue = card.getCardValue();
            switch(cardValue){
                case ACE:
                    total+=11;
                    break;
                case TWO:
                    total+=2;
                    break;
                case THREE:
                    total+=3;
                    break;

                case FOUR:
                    total+=4;
                    break;
                case FIVE:
                    total+=5;
                    break;
                case SIX:
                    total+=6;
                    break;
                case SEVEN:
                    total+=7;
                    break;
                case EIGHT:
                    total+=8;
                    break;
                case NINE:
                    total+=9;
                    break;
                case TEN:
                    total+=10;
                    break;
                case JACK:
                case QUEEN:
                case KING:
                    total+=10;
                    break;
            }
        }

        while (total > 21 && aces>0) {
            total -= 10;
            aces--;
        }
        return total;
    }

    @Override
    public boolean isToMuch(Hand hand) {
        return calculatePoints(hand)> 21;
    }

    @Override
    public void removeHand(Hand hand) {
        hand.getCards().clear();
    }
}
