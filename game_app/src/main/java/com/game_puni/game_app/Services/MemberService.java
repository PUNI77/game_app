package com.game_puni.game_app.Services;

import com.game_puni.game_app.entity.Member;
import com.game_puni.game_app.entity.playedGame;
import com.game_puni.game_app.entity.recharge;
import com.game_puni.game_app.repository.MemberRepository;
import com.game_puni.game_app.repository.RechargeRepository;
import com.game_puni.game_app.repository.PlayedGameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final RechargeRepository rechargeRepository;
    private final PlayedGameRepository playedGameRepository;

    public MemberService(MemberRepository memberRepository, RechargeRepository rechargeRepository, PlayedGameRepository playedGameRepository) {
        this.memberRepository = memberRepository;
        this.rechargeRepository = rechargeRepository;
        this.playedGameRepository = playedGameRepository;
    }

    // CREATE MEMBERSHIP
    @Transactional
    public Member createMember(Member member) {
        member.setBalance(BigDecimal.ZERO);
        return memberRepository.save(member);
    }

    // MEMBER SEARCH
    public Member findMemberByPhone(String phone) {
        return memberRepository.findByPhone(phone);
    }

    // RECHARGE BALANCE
    @Transactional
    public Member rechargeBalance(Long memberId, BigDecimal amount) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with ID: " + memberId));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Recharge amount must be positive.");
        }

        member.rechargeBalance(amount);

        recharge recharge = new recharge();
        recharge.setMember(member);
        recharge.setAmount(amount);
        rechargeRepository.save(recharge);

        return memberRepository.save(member);
    }

    // HISTORY TABS
    public List<recharge> getRechargeHistory(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found."));
        return rechargeRepository.findByMemberOrderByDateTimeDesc(member);
    }
    
    public List<playedGame> getPlayedGamesHistory(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found."));
        return playedGameRepository.findByMemberOrderByDateTimeDesc(member);
    }
}
