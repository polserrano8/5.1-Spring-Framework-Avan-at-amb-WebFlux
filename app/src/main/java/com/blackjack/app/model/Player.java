package com.blackjack.app.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;

@Getter
@Setter
@Table("players")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Player{

@Id
@Column("id")
private Long playerId;

@Column("name")
@Schema(description = "Name of the Player", example = "James")
private String playerName;

@Column("surname")
@Schema(description = "Surname of the Player", example = "Vowels")
private String playerSurname;

@Column("email")
@Schema(description = "Email of the Player", example = "jamesvowels@gmail.com")
private String playerEmail;

@Column("games_played")
@Schema(description = "Number of games the player has played", example = "10")
private int gamesPlayed;

@Column("games_won")
@Schema(description = "Number of games the player has won", example = "6")
private int gamesWon;

@Column("games_lost")
@Schema(description = "Number of games the player has loss", example = "6")
private int gamesLost;

@Column("games_tied")
@Schema(description = "Number of games tied", example = "2")
private int gamesTied;

@Column("created_at")
@Schema(description = "Date and time when the player was created", example = "2025-07-05T14:30:00")
private LocalDateTime createdAt;



}
