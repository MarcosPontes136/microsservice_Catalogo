# 📦 Microsservice de Catálogo de Produtos

> **Status:** 🚧 **Em Construção** (Work in Progress)

Este projeto é um **Microsserviço** desenvolvido em **Java 17** e migrado para **Java 25**  utilizando o framework **Spring Boot WebFlux**. O objetivo é fornecer uma API **reativa** e de alta performance para gerenciar um catálogo de produtos (preços, status, descontos e imagens).

O projeto segue os princípios da **Clean Architecture** e **Domain-Driven Design (DDD)** para garantir escalabilidade, testabilidade e desacoplamento.
---

## 🚀 Funcionalidades (Em desenvolvimento)

- [x] Criar novo produto (`POST`)
- [x] Listar todos os produtos (`GET`)
- [x] Buscar produto por nome (`GET`)
- [x] Remover produto (`DELETE`)
- [ ] Atualizar produto (`PUT`) - *Em construção*
- [ ] Upload de imagem em base64
- [ ] Documentação Swagger/OpenAPI
---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot WebFlux** (Programação Reativa/Non-blocking)
- **Spring Data Reactive**
- **Maven** (Gerenciamento de dependências)
- **Docker** (Containerização)
- **Clean Architecture** (Arquitetura Limpa)
---

## 🏛️ Arquitetura do Projeto

O projeto está estruturado em camadas para separar as regras de negócio da infraestrutura:

1.  **Domain (Regras de Negócio):**
    - `model`: Entidades e modelos de domínio (`CatalogoModel`).
    - `useCase`: Lógica de negócio específica (ex: `CriarProdutoUseCase`).
    - `port`: Interfaces (contratos) que definem o que o sistema faz.
2.  **Adapter (Adapters):**
    - `input`: Controllers REST que recebem as requisições.
    - `output`: Implementações de infraestrutura (Repositórios, conversões).
3.  **Config:** Configurações globais (CORS, Swagger, WebFlux).
---

## 🗄️ Banco de Dados e Modelo

O sistema utiliza armazenamento para dados textuais, numéricos e binários (imagens).

### Tabela: `Product`

| Coluna       | Tipo          | Descrição                  |
|--------------|---------------|----------------------------|
| ID           | binary(16)    | Chave Primária (UUID)      |
| PRICE        | double        | Preço do produto           |
| STATUS       | varchar(50)   | Status do produto          |
| DISCOUNTED   | varchar(50)   | Indica se está em promoção |
| DISCOUNT     | double        | Valor do desconto          |
| NAME         | varchar(255)  | Nome do produto            |
| DESCRIPTION  | text          | Descrição detalhada        |
| IMAGE        | mediumblob    | Imagem do produto (BLOB)   |
---

## 📡 Endpoints da API

A base da URL é: `http://localhost:8080`

### 1. Criar Produto
**POST** `/product`

Cria um novo item no catálogo.

