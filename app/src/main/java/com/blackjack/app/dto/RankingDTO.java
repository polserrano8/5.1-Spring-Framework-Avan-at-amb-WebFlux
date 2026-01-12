package com.blackjack.app.dto;

import lombok.Data;
import lombok.Getter;
import com.blackjack.app.model.Player;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Data
@Getter
public class RankingDTO {

    private int position;
    private String name;
    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private int gamesTied;
    private String winPercentage;

    public RankingDTO(int position, Player player) {
        this.position = position;
        this.name = player.getPlayerName();
        this.gamesPlayed = player.getGamesPlayed();
        this.gamesWon = player.getGamesWon();
        this.gamesLost = player.getGamesLost();
        this.gamesTied = player.getGamesTied();
        double percentageWon = gamesPlayed > 0 ? (gamesWon * 100.0) / gamesPlayed : 0.0;
        this.winPercentage = new BigDecimal(percentageWon )
                .setScale(2, RoundingMode.HALF_UP)
                .toString() + "%";
    }

}
