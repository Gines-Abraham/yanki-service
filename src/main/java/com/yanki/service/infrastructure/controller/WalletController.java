package com.yanki.service.infrastructure.controller;

import com.yanki.service.dto.CreateWalletRequest;
import com.yanki.service.dto.WalletDocument;
import com.yanki.service.infrastructure.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/wallets")
public class WalletController {

    private final WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<ResponseEntity<WalletDocument>> create(
            @Valid @RequestBody CreateWalletRequest request) {

        return service.create(request)
                .map(wallet ->
                        ResponseEntity.status(HttpStatus.CREATED)
                                .body(wallet)
                );
    }

    @GetMapping("/phone/{phone}")
    public Mono<ResponseEntity<WalletDocument>> findByPhone(
            @PathVariable String phone) {

        return service.findByPhone(phone)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
