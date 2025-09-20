package com.game_puni.game_app.Services;


import com.game_puni.game_app.entity.Game;
import com.game_puni.game_app.repository.GameRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    // ADD GAME
    public Game saveGame(Game game) {
        return gameRepository.save(game);
    }

    // LIST GAMES
    public List<Game> findAllGames() {
        return gameRepository.findAll();
    }
}
