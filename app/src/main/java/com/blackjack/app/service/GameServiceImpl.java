package com.blackjack.app.service;

import com.blackjack.app.exceptions.GameFinishedException;
import com.blackjack.app.exceptions.GameNotFoundException;
import com.blackjack.app.model.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import com.blackjack.app.repository.mongo.GameRepository;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class GameServiceImpl implements GameService{
    private final GameRepository gameRepository;
    private final DeckService deckService;
    private final HandService handService;
    private final PlayerService playerService;


    public Mono<Game> createGame(String playerName, String playerSurname, String playerEmail) {
        String safeSurname = playerSurname == null ? "" : playerSurname;
        String safeEmail = playerEmail == null ? "" : playerEmail;
        return playerService.getByName(playerName)
                .switchIfEmpty(
                        playerService.newPlayer(new Player(
                                null, playerName, safeSurname, safeEmail, 0,0,0,0,LocalDateTime.now()))
                )
                .flatMap(player -> {
                    Game game = new Game();
                    game.setPlayer(player);
                    game.setGameStatus(GameStatus.NEW);


                    Deck deck = deckService.createDeck();
                    deckService.shuffle(deck);
                    game.setDeckPlayed(deck);

                    game.setPlayerHand(new Hand());
                    game.setDealerHand(new Hand());

                    handService.addCardToHand(game.getPlayerHand(), deckService.drawCard(deck));
                    handService.addCardToHand(game.getPlayerHand(), deckService.drawCard(deck));
                    handService.addCardToHand(game.getDealerHand(), deckService.drawCard(deck));
                    handService.addCardToHand(game.getDealerHand(), deckService.drawCard(deck));
                    int playerPoints = handService.calculatePoints(game.getPlayerHand());
                    int dealerPoints = handService.calculatePoints(game.getDealerHand());
                    game.setPlayerPoints(playerPoints);
                    game.setDealerPoints(dealerPoints);
                    return gameRepository.save(game);
                });
    }


    public Mono<Game> getGameById(String id) {
        return gameRepository.findById(id)
                .switchIfEmpty(Mono.error(new GameNotFoundException("Game not found with id: " + id)));
    }


    public Mono<Void> deleteGameById(String id) {
        return gameRepository.findById(id)
                .switchIfEmpty(Mono.error(new GameNotFoundException("Game not found with id: " + id)))
                .flatMap(game -> gameRepository.deleteById(id));
    }


    public Mono<Game> playerHit(String gameId) {
        return getGameById(gameId)
                .flatMap(game -> {
                    if (game.getStatus() == GameStatus.FINISHED) {
                        return Mono.error(new GameFinishedException("Game has already finished"));
                    }
                    Deck deck = game.getDeckPlayed();
                    Card card = deckService.drawCard(deck);
                    handService.addCardToHand(game.getPlayerHand(), card);

                    int points = handService.calculatePoints(game.getPlayerHand());
                    game.setPlayerPoints(points);
                    if (points > 21) {
                        game.setGameStatus(GameStatus.FINISHED);
                        game.setGameResult(GameResult.DEALER_WIN);
                        return gameRepository.save(game)
                                .flatMap(
                                        gamea -> playerService.updateStats(gamea.getPlayer().getPlayerName(), GameResult.DEALER_WIN).thenReturn(gamea)
                                );
                    } else {
                        game.setGameStatus(GameStatus.IN_PROGRESS);
                        return gameRepository.save(game);
                    }
                });
    }


    public Mono<Game> playerStand(String gameId) {
        return getGameById(gameId)
                .flatMap(game -> {
                    Deck deck = game.getDeckPlayed();

                    while (handService.calculatePoints(game.getDealerHand()) < 17) {
                        Card card = deckService.drawCard(deck);
                        handService.addCardToHand(game.getDealerHand(), card);
                    }
                    int playerPoints = handService.calculatePoints(game.getPlayerHand());
                    int dealerPoints = handService.calculatePoints(game.getDealerHand());
                    game.setPlayerPoints(playerPoints);
                    game.setDealerPoints(dealerPoints);
                    // Al terminar, marcamos FINISHED
                    game.setGameStatus(GameStatus.FINISHED);
                    GameResult result = determineResult(playerPoints, dealerPoints);
                    game.setGameResult(result);
                    return gameRepository.save(game)
                            .flatMap(savedGame -> playerService.updateStats(savedGame.getPlayer().getPlayerName(), result)
                                    .thenReturn(savedGame));
                });
    }
    private GameResult determineResult(int playerPoints, int dealerPoints) {
        if (playerPoints > 21) {
            return GameResult.DEALER_WIN;
        } else if (dealerPoints > 21) {
            return GameResult.PLAYER_WIN;
        } else if (playerPoints > dealerPoints) {
            return GameResult.PLAYER_WIN;
        } else if (dealerPoints > playerPoints) {
            return GameResult.DEALER_WIN;
        } else {
            return GameResult.TIE;
        }
    }
}
