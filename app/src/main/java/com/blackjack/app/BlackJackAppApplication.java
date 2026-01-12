package com.blackjack.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication
@EnableReactiveMongoRepositories(basePackages = "com/blackjack/app/repository/mongo")
@EnableR2dbcRepositories(basePackages = "com/blackjack/app/repository/r2dbc")
public class BlackJackAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlackJackAppApplication.class, args);
	}

}
