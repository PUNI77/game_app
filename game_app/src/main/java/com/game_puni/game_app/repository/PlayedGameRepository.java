package com.game_puni.game_app.repository;

import com.game_puni.game_app.entity.Member;
import com.game_puni.game_app.entity.playedGame;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlayedGameRepository extends JpaRepository<playedGame, Long> {
    List<playedGame> findByMemberOrderByDateTimeDesc(Member member);
}
