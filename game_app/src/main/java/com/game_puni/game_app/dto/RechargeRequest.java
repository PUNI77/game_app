package com.game_puni.game_app.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class RechargeRequest {
    private Long memberId;
    private BigDecimal amount;
}
