package com.microsservice.Catalogo.domain.useCase.buscarProduto.buscarPorNome;

import java.util.List;

import org.springframework.stereotype.Component;

import com.microsservice.Catalogo.domain.port.input.buscarProduto.buscarPorNome.IBuscarPorNomeUseCase;
import com.microsservice.Catalogo.domain.port.output.buscarProduto.buscarPorNome.IBuscarPorNomeAdapter;
import com.microsservice.Catalogo.dto.CatalogoDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class BuscarPorNomeUseCase implements IBuscarPorNomeUseCase {
        private final IBuscarPorNomeAdapter iBuscarPorNomeAdapter;

        @Override
        public Mono<List<CatalogoDTO>> buscarPorNome(String nome, Double preco) {
                log.info("[buscarPorNome] - Iniciando fluxo do serviço no useCase.");

                return iBuscarPorNomeAdapter.buscarPorNome(nome, preco)
                                // Se a lista retornada for vazia, lança um erro customizado
                                .filter(list -> !list.isEmpty())
                                .switchIfEmpty(Mono.error(
                                                new RuntimeException("[buscarPorNome] - Nenhum produto encontrado")))
                                .doOnSuccess(list -> log.info("[buscarPorNome] - Sucesso ao buscar produto"));
        }
}
