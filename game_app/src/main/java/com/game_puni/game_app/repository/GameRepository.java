package com.game_puni.game_app.repository;

import com.game_puni.game_app.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}
