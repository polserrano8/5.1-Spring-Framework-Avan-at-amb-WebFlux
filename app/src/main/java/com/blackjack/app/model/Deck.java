package com.blackjack.app.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Deck {
    private List<Card> deck;
    public Deck(List<Card> deck){
        this.deck = deck != null ? deck : new ArrayList<>();
    }
    public Deck(){
        this.deck = new ArrayList<>();
    }

    @JsonIgnore
    public Deck getCardsToDeck(){
        if (deck == null) {
            deck = new ArrayList<>();
        }
        for(CardSuit suit: CardSuit.values()){
            for(CardValue value : CardValue.values()){
                deck.add(new Card(suit,value));
            }
        }
        shuffle();
        return this;
    }
    public List<Card> getDeck() {
        return deck;
    }
    public Card getCard(){
        if(deck.isEmpty()) throw new IllegalStateException("The deck is empty.Please first add some cards");
        return deck.removeFirst();
    }
    public List<Card> getCards(){
        return this.deck.stream().collect(Collectors.toList());
    }

    public void setDeck(ArrayList<Card> deck) {
        this.deck = deck != null ? deck : new ArrayList<>();
    }
    public void createFullDeck(){}
    public void shuffle(){
        ArrayList<Card> shuffled = new ArrayList<Card>();
        while(deck.size()>0){
            int cardToPull = (int)(Math.random()*(deck.size()-1));
            shuffled.add(this.deck.get(cardToPull));
            deck.remove(cardToPull);
        }
        deck= shuffled;
    }
    public Card getCard(int cardToPull){
        if(deck.isEmpty()) throw new IllegalStateException("The deck is empty.Please first add some cards");
        try {
            return this.deck.get(cardToPull);
        } catch (IndexOutOfBoundsException e1) {
           System.err.println("The card you're trying to pull is not in the deck. Please insert that card before.");
        }
        return null;
    }
    public void addCard(Card card){
        deck.add(card);
    }
    public void draw(){}

    public int deckSize(){
        return deck.size();
    }

}
