package com.microsservice.Catalogo.domain.useCase.criarProduto;

import com.microsservice.Catalogo.domain.port.input.CriarProduto.ICriarProdutoUseCase;
import com.microsservice.Catalogo.domain.port.output.criarProduto.ICriarProdutoAdapter;
import com.microsservice.Catalogo.domain.model.CatalogoModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class CriarProdutoUseCase implements ICriarProdutoUseCase {
        private final ICriarProdutoAdapter iCriarProdutoAdapter;

        @Override
        public Mono<CatalogoModel> salvarProduto(CatalogoModel messageModel) {
                log.info("[criarProduto] - Iniciando fluxo do serviço no useCase.");

                return iCriarProdutoAdapter.salvarProduto(messageModel)
                                .filter(produto -> produto.getId() != null && !produto.getName().isEmpty())
                                .switchIfEmpty(Mono.error(
                                                new RuntimeException("[criarProduto] - Nenhum produto criado com sucesso")))
                                .doOnSuccess(list -> log.info("[criarProduto] - Sucesso ao criar produto"));
        }
}