package com.microsservice.Catalogo.domain.port.input.removerProduto;

import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

public interface IRemoverProdutoUseCase {
    Mono<Map<String, Object>> removerProduto (UUID id);
}