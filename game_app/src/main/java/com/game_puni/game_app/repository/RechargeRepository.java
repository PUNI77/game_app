package com.game_puni.game_app.repository;

import com.game_puni.game_app.entity.Member;
import com.game_puni.game_app.entity.recharge;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface RechargeRepository extends JpaRepository<recharge, Long> {
    List<recharge> findByMemberOrderByDateTimeDesc(Member member);
    List<recharge> findByDateTimeGreaterThanEqual(LocalDateTime dateTime);
}

