package com.game_puni.game_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories // Not always necessary, but good practice if packages differ
public class GamingClubAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(GamingClubAppApplication.class, args);
    }
}
