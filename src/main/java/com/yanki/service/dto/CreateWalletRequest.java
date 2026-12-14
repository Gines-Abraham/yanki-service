package com.yanki.service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateWalletRequest(
        @NotBlank String phoneNumber,
        @NotBlank String documentNumber,
        @NotBlank @Email String email,
        String debitCardId
) {
}
