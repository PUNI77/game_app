package com.game_puni.game_app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.lang.reflect.Member;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class recharge {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Member member; 

    private BigDecimal amount;
    private LocalDateTime dateTime = LocalDateTime.now();

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Member getMember() {
        return member;
    }
    public void setMember(Member member) {
        this.member = member;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public LocalDateTime getDateTime() {
        return dateTime;
    }
    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
    public recharge(){}
    public recharge(Long id, Member member, BigDecimal amount){
        this.id = id;
        this.amount = amount;
        this.member = member;
    }
    public void setMember(com.game_puni.game_app.entity.Member member2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setMember'");
    }
    
}
