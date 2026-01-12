package com.blackjack.app.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Setter
@Getter
public class NewGameDTO {
    @NotBlank(message = "Player name is required")
    private String playerName;
    private String playerSurname;
    private String playerEmail;

    public NewGameDTO() {
    }

    public NewGameDTO(String playerName) {
        this.playerName = playerName;
    }

    public NewGameDTO(String playerName, String playerSurname, String playerEmail) {
        this.playerName = playerName;
        this.playerSurname = playerSurname;
        this.playerEmail = playerEmail;
    }
}
