package com.game_puni.game_app.repository;

import com.game_puni.game_app.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
    Member findByPhone(String phone);
}
