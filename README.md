# Testes unitários de uma API de estoque

[![Testes](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/workflows/ci.yml/badge.svg)](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/workflows/ci.yml)

Exercício de teste de caixa branca e TDD em uma API REST de estoque de cervejas, com **JUnit 5**, **Mockito**, **Hamcrest** e **MockMvc**.

> **Crédito:** o projeto base é de [rpeleias-v1/beer_api_digital_innovation_one](https://github.com/rpeleias-v1/beer_api_digital_innovation_one), feito para uma aula da Digital Innovation One (DIO). Este repositório é um fork com a minha resolução do exercício, feita com apoio do Claude Code.

## O que fiz neste fork

- **Saída de estoque (`decrement`):** implementei o método no serviço e a rota no controller, a partir dos testes que a aula deixava comentados.
- **10 cenários a mais para completar o exercício:** 5 no serviço e 5 no controller, incluindo os casos de erro.
- **Correção de um teste:** o de lista vazia usava uma lista com um item. Agora ele verifica mesmo a resposta vazia.
- **Correção de defeito com TDD:** as rotas de estoque aceitavam quantidade negativa. O ciclo completo está em [TDD.md](TDD.md).
- **Verificações extras:** nos casos de erro, os testes confirmam que nada foi salvo ou excluído.
- **Documentação:** rotas de entrada e saída descritas no Swagger e comentários explicando a estratégia dos testes.
- **Execução automática:** os testes rodam no GitHub Actions a cada envio.

## O que é testado

| Camada | Testes | Como |
|---|---|---|
| Serviço (`BeerServiceTest`) | 16 | Regras de negócio, com o repositório simulado |
| Controller (`BeerControllerTest`) | 26 | Rotas, status HTTP, JSON e validação, com o serviço simulado |
| Aplicação (`BeerstockApplicationTests`) | 1 | Inicialização do Spring |
| **Total** | **43** | |

Resultado detalhado da última execução registrada: [RESULTADO-TESTES.md](RESULTADO-TESTES.md).

### Cenários por funcionalidade

| Funcionalidade | Sucesso | Erro |
|---|---|---|
| Cadastrar | Cerveja criada | Nome repetido, campo obrigatório ausente |
| Buscar por nome | Encontrada | Não encontrada |
| Listar | Com itens, vazia | |
| Excluir | Excluída | Id inexistente |
| Entrada de estoque | Quantidade somada, limites 1 e 100 | Acima do máximo, id inexistente, quantidade negativa, zero, 101 ou vazia |
| Saída de estoque | Quantidade subtraída, estoque zerado, limites 1 e 100 | Abaixo de zero, id inexistente, quantidade negativa, zero, 101 ou vazia |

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

Pela leitura do código, o cadastro de cerveja ainda não tem valor mínimo para a quantidade e para o máximo do estoque, nem impede uma quantidade inicial maior que esse máximo. É o próximo candidato a um ciclo de TDD.
