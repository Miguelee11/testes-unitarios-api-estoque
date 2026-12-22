# Testes unitários de uma API de estoque

[![Testes](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/workflows/ci.yml/badge.svg)](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/workflows/ci.yml)

Exercício de teste de caixa branca e TDD em uma API REST de estoque de cervejas, com **JUnit 5**, **Mockito**, **Hamcrest** e **MockMvc**.

> **Crédito:** o projeto base é de [rpeleias-v1/beer_api_digital_innovation_one](https://github.com/rpeleias-v1/beer_api_digital_innovation_one), feito para uma aula da Digital Innovation One (DIO). Este repositório é um fork com a minha resolução do exercício, feita com apoio do Claude Code.

## O que fiz neste fork

- **Saída de estoque (`decrement`):** implementei o método no serviço e a rota no controller, a partir dos testes que a aula deixava comentados.
- **10 testes a mais em relação ao ponto de partida:** 5 no serviço e 5 no controller, incluindo os casos de erro.
- **Correção de um teste:** o de lista vazia usava uma lista com um item. Agora ele verifica mesmo a resposta vazia.
- **Verificações extras:** nos casos de erro, os testes confirmam que nada foi salvo ou excluído.
- **Documentação:** rotas de entrada e saída descritas no Swagger e comentários explicando a estratégia dos testes.
- **Execução automática:** os testes rodam no GitHub Actions a cada envio.

## O que é testado

| Camada | Testes | Como |
|---|---|---|
| Serviço (`BeerServiceTest`) | 16 | Regras de negócio, com o repositório simulado |
| Controller (`BeerControllerTest`) | 14 | Rotas, status HTTP, JSON e validação, com o serviço simulado |
| Aplicação (`BeerstockApplicationTests`) | 1 | Inicialização do Spring |

### Cenários por funcionalidade

| Funcionalidade | Sucesso | Erro |
|---|---|---|
| Cadastrar | Cerveja criada | Nome repetido, campo obrigatório ausente |
| Buscar por nome | Encontrada | Não encontrada |
| Listar | Com itens, vazia | |
| Excluir | Excluída | Id inexistente |
| Entrada de estoque | Quantidade somada | Acima do máximo, id inexistente |
| Saída de estoque | Quantidade subtraída, estoque zerado | Abaixo de zero, id inexistente |

## Como executar

Requisitos: **Java 14** (o Lombok desta versão do projeto não funciona no Java 17 ou mais novo).

```shell
# Linux e macOS
./mvnw clean test

# Windows
mvnw.cmd clean test
```

Para subir a API: `./mvnw spring-boot:run` e abra `http://localhost:8080/api/v1/beers`.

## Limitação conhecida

A quantidade informada nas rotas de entrada e saída tem limite máximo, mas **não tem mínimo**. Pela leitura do código, um valor negativo passa pela validação: uma "entrada" de `-20` pode deixar o estoque negativo, e uma "saída" de `-100` pode ultrapassar o máximo.

- **Correção sugerida:** adicionar `@Min(1)` ao campo `quantity` de `QuantityDTO`.
- **Testes sugeridos:** quantidade zero e negativa nas duas rotas, com resposta `400`.
