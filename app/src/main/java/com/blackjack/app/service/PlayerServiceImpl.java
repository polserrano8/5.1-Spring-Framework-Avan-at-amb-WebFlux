package com.blackjack.app.service;

import com.blackjack.app.dto.RankingDTO;
import com.blackjack.app.exceptions.PlayerNotFoundException;
import com.blackjack.app.exceptions.UserNameExistsException;
import lombok.AllArgsConstructor;
import lombok.Data;
import com.blackjack.app.model.GameResult;
import com.blackjack.app.model.Player;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.blackjack.app.repository.r2dbc.PlayerRepository;

import java.time.LocalDateTime;

@Data
@Service
@AllArgsConstructor
public class PlayerServiceImpl implements PlayerService{

    private final PlayerRepository playerRepository;


    @Override
    public Mono<Player> getById(long id) {
        return playerRepository.findById(id)
                .switchIfEmpty(Mono.error(new PlayerNotFoundException("Player not found with id: " + id)));
    }

    @Override
    public Mono<Player> newPlayer(Player player) {
        if (player.getPlayerName() == null || player.getPlayerName().isEmpty()) {
            return Mono.error(new IllegalArgumentException("The field cannot be empty"));
        }
        return playerRepository.findByPlayerName(player.getPlayerName())
                .flatMap(existing -> Mono.error(new UserNameExistsException("There is already a player with name " + player.getPlayerName())))
                .switchIfEmpty(Mono.defer(() -> {
                    Player newPlayer = new Player();
                    newPlayer.setPlayerId(null);
                    newPlayer.setPlayerName(player.getPlayerName());
                    newPlayer.setPlayerSurname(player.getPlayerSurname() == null ? "" : player.getPlayerSurname());
                    newPlayer.setPlayerEmail(player.getPlayerEmail() == null ? "" : player.getPlayerEmail());
                    newPlayer.setGamesPlayed(0);
                    newPlayer.setGamesWon(0);
                    newPlayer.setGamesTied(0);
                    newPlayer.setGamesLost(0);
                    newPlayer.setCreatedAt(LocalDateTime.now());
                    return Mono.just(newPlayer);}))
                .cast(Player.class)
                .flatMap(playerRepository::save);
    }

    @Override
    public Mono<Player> updatePlayer(Long id, Player playerUpdates) {
        return playerRepository.findById(id)
                .switchIfEmpty(Mono.error(new PlayerNotFoundException("Player not found with the id provided: " + id)))
                .flatMap(player -> {
                    if (playerUpdates.getPlayerName() != null) {
                        if (playerUpdates.getPlayerName().isEmpty()) {
                            return Mono.error(new IllegalArgumentException("The field cannot be empty"));
                        }
                        player.setPlayerName(playerUpdates.getPlayerName());
                    }
                    if (playerUpdates.getPlayerSurname() != null) {
                        player.setPlayerSurname(playerUpdates.getPlayerSurname());
                    }
                    if (playerUpdates.getPlayerEmail() != null) {
                        player.setPlayerEmail(playerUpdates.getPlayerEmail());
                    }
                    return playerRepository.save(player);
                });
    }

    @Override
    public Mono<Player> getByName(String name) {
        return playerRepository.findByPlayerName(name)
                .switchIfEmpty(Mono.empty());
    }

    @Override
    public Mono<Player> updateStats(String playerName, GameResult gameResult) {
        return playerRepository.findByPlayerName(playerName)
                .switchIfEmpty(Mono.error(new PlayerNotFoundException("Player not found with name: " + playerName)))
                .flatMap(player -> {
                    player.setGamesPlayed(player.getGamesPlayed() + 1);
                    updatePlayerStats(player, gameResult);
                    return playerRepository.save(player);
                });
    }

    private void updatePlayerStats(Player player, GameResult result) {
        switch (result) {
            case PLAYER_WIN -> player.setGamesWon(player.getGamesWon() + 1);
            case DEALER_WIN -> player.setGamesLost(player.getGamesLost() + 1);
            case TIE -> player.setGamesTied(player.getGamesTied() + 1);
            default -> throw new IllegalStateException("Unexpected value: " + result);
        }
    }

    @Override
    public Flux<RankingDTO> getRanking() {
        return playerRepository.findAllByOrderByGamesWonDesc()
                .index()
                .map(tuple -> new RankingDTO(
                        tuple.getT1().intValue() + 1, tuple.getT2()
                ));
    }

    @Override
    public Mono<Void> deletePlayerById(Long id) {
        return playerRepository.findById(id)
                .switchIfEmpty(Mono.error(new PlayerNotFoundException("Player not found with id: " + id)))
                .flatMap(player -> playerRepository.deleteById(id));
    }
}
