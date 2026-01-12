package com.blackjack.app.service;

import com.blackjack.app.model.Card;
import com.blackjack.app.model.Deck;
import org.springframework.stereotype.Service;

@Service
public class DeckServiceImpl implements DeckService{
    public Deck createDeck(){
        return new Deck().getCardsToDeck();
    }

    @Override
    public void shuffle(Deck deck) {
        deck.shuffle();
    }

    @Override
    public Card drawCard(Deck deck) {
        if (deck.getCards().isEmpty()) {
            throw new IllegalStateException("Deck is empty");
        }
        return deck.getCard();
    }


}
