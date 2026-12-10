package com.microsservice.Catalogo.adapter.output.removerProduto;

import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.microsservice.Catalogo.domain.port.output.removerProduto.IRemoverProdutoAdapter;
import com.microsservice.Catalogo.repositories.CatalogoRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@Service
public class RemoverProdutoAdapter implements IRemoverProdutoAdapter {

    private final CatalogoRepository catalogoRepository;

    @Override
    public Mono<Map<String, Object>> removerProduto(UUID id) {
        log.info("[removerProduto] - Tentando remover Produto: {}", id);

        return catalogoRepository.existsById(id)
                .flatMap(exists -> {
                    if (Boolean.FALSE.equals(exists)) {
                        log.warn("[removerProduto] - Produto com id {} não encontrado.", id);
                        return Mono.<Map<String, Object>>error(new IllegalArgumentException("Produto não encontrado"));
                    }

                    return catalogoRepository.deleteById(id)
                            .then(Mono.just(Map.<String, Object>of("mensagem", "Produto removido com sucesso")));
                })
                .doOnError(e -> log.error("[removerProduto] - Erro ao remover Produto: {}", e.getMessage()));
    }
}