package com.blackjack.app.repository.r2dbc;

import com.blackjack.app.model.Player;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface PlayerRepository extends R2dbcRepository<Player,Long> {
    Mono<Player> findByPlayerName(String name);
    Flux<Player> findAllByOrderByGamesWonDesc();
}
