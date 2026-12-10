package com.microsservice.Catalogo.domain.port.output.removerProduto;

import java.util.Map;
import java.util.UUID;

import reactor.core.publisher.Mono;

public interface IRemoverProdutoAdapter {
    Mono<Map<String, Object>> removerProduto(UUID id);
}