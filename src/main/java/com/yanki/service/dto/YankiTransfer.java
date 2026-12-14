package com.yanki.service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record YankiTransfer(

        String id,
        String senderWalletId,
        String receiverWalletId,
        BigDecimal amount,
        LocalDateTime transferDate

) {
}
