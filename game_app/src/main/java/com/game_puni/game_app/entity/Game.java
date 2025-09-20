package com.game_puni.game_app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;


@Entity 
public class Game {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private BigDecimal pricePerHour;
    private String description;
    private Integer minPlayers;
    private Boolean multipleAllowed;


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }
    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Integer getMinPlayers() {
        return minPlayers;
    }
    public void setMinPlayers(Integer minPlayers) {
        this.minPlayers = minPlayers;
    }
    public Boolean getMultipleAllowed() {
        return multipleAllowed;
    }
    public void setMultipleAllowed(Boolean multipleAllowed) {
        this.multipleAllowed = multipleAllowed;
    }
    public Game(){}
    public Game(String name, Long id, BigDecimal pricePerHour, String description, Integer minPlayers, Boolean multipleAllowed){
        this.name = name;
        this.id = id;
        this.pricePerHour = pricePerHour;
        this.description = description;
        this.minPlayers = minPlayers;
        this.multipleAllowed = multipleAllowed;
    }
}
