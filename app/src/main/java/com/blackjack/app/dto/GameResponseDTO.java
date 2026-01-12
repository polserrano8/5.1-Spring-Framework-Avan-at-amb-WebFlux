package com.blackjack.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameResponseDTO {
    private String gameStatus;
    private int playerPoints;
    private int dealerPoints;
    private HandDTO playerCards;
    private HandDTO dealerCards;

}
