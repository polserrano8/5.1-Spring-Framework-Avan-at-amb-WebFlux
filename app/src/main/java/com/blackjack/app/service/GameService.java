package com.blackjack.app.service;

import com.blackjack.app.model.Game;
import reactor.core.publisher.Mono;

public interface GameService {
    Mono<Game> createGame(String playerName, String playerSurname, String playerEmail);

    Mono<Game> getGameById(String id);

    Mono<Void> deleteGameById(String id);

    Mono<Game> playerHit(String gameId);

    Mono<Game> playerStand(String gameId);
}
