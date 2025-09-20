package com.game_puni.game_app.controller;

import com.game_puni.game_app.dto.RechargeRequest; // Create this DTO
import com.game_puni.game_app.entity.Member;
import com.game_puni.game_app.entity.recharge;
import com.game_puni.game_app.Services.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// --- DTO for Recharge Request (to be created) ---
// class RechargeRequest { private Long memberId; private BigDecimal amount; ... }


@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // ----------------------------------------------------
    // 1. Handles 'CREATE MEMBERSHIP' (from Membership Page)
    // ----------------------------------------------------
    @PostMapping // POST: /api/members
    public ResponseEntity<Member> createMembership(@RequestBody Member member) {
        Member newMember = memberService.createMember(member);
        return new ResponseEntity<>(newMember, HttpStatus.CREATED);
    }

    // ----------------------------------------------------
    // 2. Handles 'MEMBER SEARCH' (from Member Search Page)
    // ----------------------------------------------------
    @GetMapping("/search") // GET: /api/members/search?phone=1234567890
    public ResponseEntity<Member> searchMemberByPhone(@RequestParam String phone) {
        Member member = memberService.findMemberByPhone(phone);
        if (member != null) {
            return ResponseEntity.ok(member); // Found member
        } else {
            return ResponseEntity.notFound().build(); // Member not found
        }
    }

    // ----------------------------------------------------
    // 3. Handles 'RECHARGE' (Implied on Member Page)
    // ----------------------------------------------------
    @PostMapping("/recharge") // POST: /api/members/recharge
    public ResponseEntity<Member> rechargeMemberBalance(@RequestBody RechargeRequest request) {
        try {
            Member updatedMember = memberService.rechargeBalance(request.getMemberId(), request.getAmount());
            return ResponseEntity.ok(updatedMember);
        } catch (RuntimeException e) {
            // Handle member not found or negative amount
            return new ResponseEntity("Error: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    
    // ----------------------------------------------------
    // 4. Handles 'RECHARGE HISTORY' (From Member Page Tab)
    // ----------------------------------------------------
    @GetMapping("/{memberId}/recharge-history") // GET: /api/members/1/recharge-history
    public ResponseEntity<List<recharge>> getRechargeHistory(@PathVariable Long memberId) {
        try {
            List<recharge> history = memberService.getRechargeHistory(memberId);
            return ResponseEntity.ok(history);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
