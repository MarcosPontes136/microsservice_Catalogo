package com.microsservice.Catalogo.domain.useCase.removerProduto;

import com.microsservice.Catalogo.domain.port.input.removerProduto.IRemoverProdutoUseCase;
import com.microsservice.Catalogo.domain.port.output.removerProduto.IRemoverProdutoAdapter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class RemoverProdutoUseCase implements IRemoverProdutoUseCase {
    private final IRemoverProdutoAdapter iRemoverProdutoAdapter;

    @Override
    public Mono<Map<String, Object>> removerProduto (UUID id) {
        log.info("[removerProduto] - Iniciando fluxo do serviço no useCase.");

        return iRemoverProdutoAdapter.removerProduto(id)
                .filter(produto -> !produto.isEmpty())
                        .switchIfEmpty(Mono.error(new RuntimeException("[removerProduto] - Erro ao remover produto")))
                        .doOnSuccess(list -> log.info("[removerProduto] - Sucesso ao remover produto"));
    }
}