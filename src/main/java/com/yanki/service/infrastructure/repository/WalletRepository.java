package com.yanki.service.infrastructure.repository;

import com.yanki.service.dto.WalletDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface WalletRepository
        extends ReactiveMongoRepository<WalletDocument, String> {

    Mono<WalletDocument> findByPhoneNumber(String phoneNumber);

    Mono<Boolean> existsByPhoneNumber(String phoneNumber);
}
