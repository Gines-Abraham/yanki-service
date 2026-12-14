package com.yanki.service.dto;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "wallets")
public record WalletDocument(
        @Id String id,
        String phoneNumber,
        String documentNumber,
        String email,
        String debitCardId
) {
}
