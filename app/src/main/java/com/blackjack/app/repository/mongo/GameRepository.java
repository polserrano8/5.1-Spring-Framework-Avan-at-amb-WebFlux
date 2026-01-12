package com.blackjack.app.repository.mongo;

import com.blackjack.app.model.Game;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends ReactiveMongoRepository<Game,String> {

}
