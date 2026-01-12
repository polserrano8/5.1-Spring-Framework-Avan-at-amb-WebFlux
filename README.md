# BlackJack App Backend

Reactive REST API for a Blackjack game with player profiles and ranking.

## Features
- Create and play Blackjack games (hit/stand flow)
- Persist games in MongoDB (reactive)
- Persist players and stats in PostgreSQL via R2DBC
- Player ranking by wins
- OpenAPI/Swagger UI documentation

## Tech Stack
- Java 21
- Spring Boot 4.0.0-RC1
- Spring WebFlux (reactive)
- Spring Data Reactive MongoDB
- Spring Data R2DBC (PostgreSQL)
- Springdoc OpenAPI (Swagger UI)
- Lombok
- Maven

## Project Structure
```
src/main/java/com/blackjack/app
  config/
  controler/
  dto/
  exceptions/
  model/
  repository/
    mongo/
    r2dbc/
  service/
```

## Requirements
- Java 21
- MongoDB running locally
- PostgreSQL running locally
- Maven (or use the Maven wrapper included in the repo)

## Configuration
Main settings live in `src/main/resources/application.properties`:
```
server.port=8099

spring.data.mongodb.uri=mongodb://root:root@localhost:27017/blackjack?authSource=admin
spring.data.mongodb.database=blackjack

spring.r2dbc.url=r2dbc:postgresql://localhost:5432/postgres
spring.r2dbc.username=postgre_user
spring.r2dbc.password=user1234
```
Adjust these values to match your local databases.

## Run Locally
From the project root:
```
./mvnw spring-boot:run
```
On Windows:
```
mvnw.cmd spring-boot:run
```

The API will start on:
```
http://localhost:8099
```

## API Documentation
- Swagger UI: `http://localhost:8099/docs`
- OpenAPI JSON: `http://localhost:8099/v3/api-docs`

## REST API
Base URL: `http://localhost:8099`

### Game endpoints
| Method | Path | Description |
| --- | --- | --- |
| POST | `/game/new` | Create a new game (creates player if needed) |
| GET | `/game/{id}` | Get game by id |
| DELETE | `/game/{id}/delete` | Delete game by id |
| POST | `/game/{id}/hit` | Player draws a card |
| POST | `/game/{id}/stand` | Player stands, dealer plays |

Example create game:
```bash
curl -X POST "http://localhost:8099/game/new" \
  -H "Content-Type: application/json" \
  -d "{\"playerName\":\"Johan\",\"playerSurname\":\"Cruyf\",\"playerEmail\":\"chupachups@barca.com\"}"
```

### Player endpoints
| Method | Path | Description |
| --- | --- | --- |
| POST | `/player/new` | Create a player |
| PUT | `/player/{id}/updateName` | Update player name/surname/email |
| GET | `/player/{id}` | Get player by id |
| DELETE | `/player/{id}` | Delete player by id |
| GET | `/player/ranking` | Ranking sorted by wins |

Example ranking:
```bash
curl "http://localhost:8099/player/ranking"
```

## Domain Model
- Game: player, deck, hands, points, status, result, timestamps.
- Player: name, surname, email, and stats (played, won, lost, tied).
- Deck/Hand/Card: gameplay helpers for Blackjack rules.

## Game Flow Summary
- Create game: creates or reuses a player, builds a deck, deals initial cards, stores game.
- Hit: draws a card for the player, updates points, ends game if bust.
- Stand: dealer draws until 17+, compares points, sets result, updates player stats.

## Error Handling
Custom exceptions live in `src/main/java/com/blackjack/app/exceptions` with a common
`ErrorResponse` payload (status, message, path, timestamp). See that package for details.

## Tests
Run the test suite:
```
./mvnw test
```

## Notes
- The Swagger config is in `src/main/java/com/blackjack/app/config/SwaggerConfiguration.java`.
- A GraphQL codegen plugin is configured (see `HELP.md`) but no schema is included by default.
