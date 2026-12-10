package com.microsservice.Catalogo.adapter.output.criarProduto;

import com.microsservice.Catalogo.domain.port.output.criarProduto.ICriarProdutoAdapter;
import com.microsservice.Catalogo.domain.model.CatalogoModel;
import com.microsservice.Catalogo.domain.model.CatalogoModelValidator;
import com.microsservice.Catalogo.repositories.CatalogoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@Service
public class CriarProdutoAdapter implements ICriarProdutoAdapter {

    private final CatalogoRepository catalogoRepository;
    private final CatalogoModelValidator catalogoModelValidator;

    @Override
    public Mono<CatalogoModel> salvarProduto(CatalogoModel catalogoModel) {
        log.info("[criarProduto] - Tentando montar Produto: {}", catalogoModel.getName());

        try {
            catalogoModelValidator.validationModel(catalogoModel);
        } catch (Exception e) {
            log.error("[criarProduto] - Erro de validação: {}", e.getMessage());
            return Mono.error(e);
        }

        log.info("[criarProduto] - Produto validado com sucesso. Salvando...");

        return catalogoRepository.save(catalogoModel)
                .doOnSuccess(saved -> log.info("[criarProduto] - Produto salvo com sucesso: {}", saved.getName()))
                .doOnError(e -> log.error("[criarProduto] - Erro ao salvar produto", e));
    }
}
