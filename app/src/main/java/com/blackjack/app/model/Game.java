package com.blackjack.app.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@Table("games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID, generator = "game_id_seq")
    private String id;
    private String playerId;
    private Player player;
    private Deck deckPlayed;
    @Column("started-at")
    private Date startedAt;
    @Column("ended-at")
    private Date endedAt;
    private GameStatus status = GameStatus.NO_STATUS;;
    @Schema(description = "Cards in the player's hand")
    private Hand playerHand;
    @Schema(description = "Points of the player's hand", example = "20")
    private int playerPoints;
    @Schema(description = "Cards in the dealer's hand")
    private Hand dealerHand;
    @Schema(description = "Points of the dealer's hand", example = "20")
    private int dealerPoints;
    @Schema(description = "Date and time when the game was created", example = "2025-12-18T04:44:00")
    private LocalDateTime createdAt;
    @Schema(description = "Winner of the game: player, dealer or tie", example = "PLAYER_WIN")
    private GameResult gameResult;
    private void dealInitialCards(){}
    public void addPlayerCard(Card card){}
    public void addDealerCard(Card card){}

    public void setGameStatus(GameStatus gameStatus) {
        this.status=gameStatus;
    }
}
