package com.blackjack.app.controler;

import com.blackjack.app.dto.RankingDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import com.blackjack.app.model.Player;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import com.blackjack.app.service.PlayerService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/player")
@Getter
@Setter
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new player", description = "Creates a new player with initial stats")
    @ApiResponse(responseCode = "201", description = "Player created successfully",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Player.class),
                    examples = @ExampleObject(value = """
                            {
                              "id": 3,
                              "name": "Pol",
                              "gamesPlayed": 4,
                              "gamesWon": 2,
                              "createdAt": "2025-12-16T13:34:03.923Z"
                            }
                            """)))
    @ApiResponse(responseCode = "400", description = "Invalid player data", content = @Content)
    @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    public Mono<ResponseEntity<Player>> creatPlayer(@RequestBody Player player) {
        return playerService.newPlayer(player)
                .map(savedPlayer -> ResponseEntity.status(HttpStatus.CREATED).body(savedPlayer));
    }

    @Operation(summary = "Update player by id")
    @ApiResponse(responseCode = "200", description = "Player updated")
    @ApiResponse(responseCode = "404", description = "Player not found")
    @PutMapping("/{id}/updateName")
    public Mono<ResponseEntity<Player>> updatePlayer(
            @PathVariable Long id,
            @RequestBody Player player) {
        return playerService.updatePlayer(id, player)
                .map(updatedPlayer -> ResponseEntity.status(HttpStatus.OK)
                        .body(updatedPlayer));

    }

    @Operation(summary = "Get player by id")
    @ApiResponse(responseCode = "200", description = "Player found")
    @ApiResponse(responseCode = "404", description = "Player not found")
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Player>> getPlayerById(@PathVariable Long id) {
        return playerService.getById(id)
                .map(player -> ResponseEntity.status(HttpStatus.OK)
                        .body(player));
    }

    @Operation(summary = "Delete player by id", description = "Removes a player by the provided id")
    @ApiResponse(responseCode = "204", description = "Player deleted successfully", content = @Content)
    @ApiResponse(responseCode = "404", description = "Player not found", content = @Content)
    @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deletePlayerById(
            @Parameter(description = "ID of the player to delete", required = true, example = "1234")
            @PathVariable Long id) {
        return playerService.deletePlayerById(id)
                .then(Mono.just(ResponseEntity.noContent().build()));
    }

    @GetMapping("/ranking")
    public Mono<ResponseEntity<List<RankingDTO>>> getRanking() {
        return playerService.getRanking()
                .collectList()
                .map(ResponseEntity::ok);
    }

}
