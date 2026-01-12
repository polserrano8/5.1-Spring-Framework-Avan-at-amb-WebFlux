package com.blackjack.app.controler;


import com.blackjack.app.dto.NewGameDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import com.blackjack.app.model.Game;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import com.blackjack.app.service.GameService;

@RestController
@RequestMapping("/game")
@AllArgsConstructor
public class GameController {

    private final GameService gameService;



    @Operation(summary = "Create a new Blackjack game")
    @ApiResponse(responseCode = "201", description = "Game created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid input data")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "DTO with the player data to start the game",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = NewGameDTO.class)
            )
    )
    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ResponseEntity<Game>> createGame(
            @Parameter(description = "DTO with the player data to start the game", required = true,
                    example = "{\"playerName\":\"Jacinto\",\"playerSurname\":\"Lopez\",\"playerEmail\":\"jacinto@example.com\"}")
            @Valid @RequestBody NewGameDTO dto
    ) {
        return gameService.createGame(dto.getPlayerName(), dto.getPlayerSurname(), dto.getPlayerEmail())
                .map(game -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body((game))
                );
    }

    @Operation(summary = "Get game details by ID")
    @ApiResponse(responseCode = "200", description = "Game found")
    @ApiResponse(responseCode = "404", description = "Game not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Game>> getGameById(
            @Parameter(description = "ID of the game to retrieve", required = true, example = "686643d6e250756520d26adb")
            @PathVariable String id
    ) {
        return gameService.getGameById(id)
                .map(game -> ResponseEntity
                        .status(HttpStatus.OK)
                        .body(game)
                );
    }

    @Operation(summary = "Delete game by ID")
    @ApiResponse(responseCode = "204", description = "Game deleted successfully")
    @ApiResponse(responseCode = "404", description = "Game not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @DeleteMapping("/{id}/delete")
    public Mono<ResponseEntity<Void>> deleteById(
            @Parameter(description = "ID of the game to delete", required = true, example = "1234")
            @PathVariable String id
    ) {
        return gameService.deleteGameById(id)
                .then(Mono.just(ResponseEntity.noContent().build()));
    }

    @PostMapping("/{id}/hit")
    public Mono<ResponseEntity<Game>> hit(@PathVariable String id) {
        return gameService.playerHit(id)
                .map(game -> ResponseEntity.ok(game));
    }

    @PostMapping("/{id}/stand")
    public Mono<ResponseEntity<Game>> stand(@PathVariable String id) {
        return gameService.playerStand(id)
                .map(game -> ResponseEntity.ok(game));
    }
}
