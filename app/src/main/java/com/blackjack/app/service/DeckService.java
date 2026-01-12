package com.blackjack.app.service;

import com.blackjack.app.model.Card;
import com.blackjack.app.model.Deck;

public interface DeckService {
    Deck createDeck();
    void shuffle(Deck deck);
    Card drawCard(Deck deck);
}
