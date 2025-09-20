package com.game_puni.game_app.controller;

import com.game_puni.game_app.entity.Game;
import com.game_puni.game_app.Services.GameService; // You need to create this service
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // ----------------------------------------------------
    // 1. Handles 'ADD GAME' (from Add Game Page)
    // ----------------------------------------------------
    @PostMapping // POST: /api/games
    public ResponseEntity<Game> addGame(@RequestBody Game game) {
        Game newGame = gameService.saveGame(game);
        return new ResponseEntity<>(newGame, HttpStatus.CREATED);
    }

    // ----------------------------------------------------
    // 2. Handles listing games (Implied by Member Page 'Games' Tab)
    // ----------------------------------------------------
    @GetMapping // GET: /api/games
    public ResponseEntity<List<Game>> getAllGames() {
        List<Game> games = gameService.findAllGames();
        return ResponseEntity.ok(games);
    }
}