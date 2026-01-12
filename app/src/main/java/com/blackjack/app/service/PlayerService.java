package com.blackjack.app.service;

import com.blackjack.app.dto.RankingDTO;
import com.blackjack.app.model.GameResult;
import com.blackjack.app.model.Player;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


public interface PlayerService {
    Mono<Player> getById(long id);
    Mono<Player> newPlayer(Player player);
    Mono<Player> updatePlayer(Long id, Player playerUpdates);
    Mono<Player> getByName(String name);
    Mono<Player> updateStats(String playerName, GameResult gameResult);
    Flux<RankingDTO> getRanking();
    Mono<Void> deletePlayerById(Long id);
}
