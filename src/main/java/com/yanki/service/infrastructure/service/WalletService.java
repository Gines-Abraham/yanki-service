package com.yanki.service.infrastructure.service;

import com.yanki.service.dto.CreateWalletRequest;
import com.yanki.service.dto.WalletDocument;
import com.yanki.service.infrastructure.repository.WalletRepository;
import com.yanki.service.util.BusinessException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class WalletService {

    private final WalletRepository repository;

    public WalletService(WalletRepository repository) {
        this.repository = repository;
    }

    public Mono<WalletDocument> create(
            CreateWalletRequest request) {

        return repository.existsByPhoneNumber(request.phoneNumber())
                .flatMap(exists -> {

                    if (exists) {
                        return Mono.error(
                                new BusinessException(
                                        "El teléfono ya tiene una billetera"
                                )
                        );
                    }

                    WalletDocument wallet = new WalletDocument(
                            null,
                            request.phoneNumber(),
                            request.documentNumber(),
                            request.email(),
                            request.debitCardId()
                    );

                    return repository.save(wallet);
                });
    }

    public Mono<WalletDocument> findByPhone(String phone) {
        return repository.findByPhoneNumber(phone);
    }
}
