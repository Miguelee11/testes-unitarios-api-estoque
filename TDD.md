# TDD — Limites da quantidade nas rotas de estoque

- **Status:** ✅ Concluído
- **Projeto:** testes-unitarios-api-estoque — **Tipo:** correção de defeito
- **Ferramentas:** Java 14, JUnit 5, Mockito e MockMvc
- **Data:** 22/12/2026
- **Conduzido com:** [prompt-tdd](https://github.com/Miguelee11/prompt-tdd)

**Técnicas usadas**

| Técnica | Motivo |
|---|---|
| Análise de valor limite | A quantidade tem mínimo e máximo |
| Suposição de erro | Campo vazio e valor negativo costumam escapar da validação |
| Teste parametrizado | A mesma regra é conferida com vários valores |
| Implementação óbvia | A correção é uma única validação |
| Teste de regressão | Os casos do defeito ficam na suíte |

## O defeito

As rotas de entrada (`/increment`) e saída (`/decrement`) tinham quantidade máxima, mas não mínima. Uma entrada de `-20` era aceita com status 200, o que permitia deixar o estoque negativo.

## 1. Requisitos

| ID | Requisito | Origem |
|---|---|---|
| RF01 | A quantidade de uma entrada ou saída é obrigatória e vai de 1 a 100 | Confirmado |
| RF02 | Quantidade fora da regra recebe erro 400 e não chega ao serviço | Confirmado |

## 2. Lista de testes

Cada caso foi aplicado às duas rotas. Todos são testes da camada web, com o serviço simulado.

| ID | RF | Quantidade | Esperado | Técnica | Antes | Depois |
|---|---|---|---|---|---|---|
| CT01 | RF01, RF02 | `-20` | Erro 400 | Suposição de erro | 🔴 | 🟢 |
| CT02 | RF01, RF02 | `0` | Erro 400 | Valor limite | 🔴 | 🟢 |
| CT03 | RF01 | `1` | Status 200 | Valor limite | 🟢 Já atendido | 🟢 |
| CT04 | RF01 | `100` | Status 200 | Valor limite | 🟢 Já atendido | 🟢 |
| CT05 | RF01, RF02 | `101` | Erro 400 | Valor limite | 🟢 Já atendido | 🟢 |
| CT06 | RF01, RF02 | vazia (`null`) | Erro 400 | Suposição de erro | 🟢 Já atendido | 🟢 |

## 3. Ciclo

| Etapa | O que aconteceu | Resultado | Commit |
|---|---|---|---|
| 🔴 Vermelho | 12 execuções novas: 6 casos em 2 rotas | 43 testes, 4 falhas | [08cc88c](https://github.com/Miguelee11/testes-unitarios-api-estoque/commit/08cc88c) |
| 🟢 Verde | `@Min(1)` no campo `quantity` | 43 testes, 0 falhas | [4e13747](https://github.com/Miguelee11/testes-unitarios-api-estoque/commit/4e13747) |
| 🔵 Refatorar | Requisição repetida extraída para `patchQuantity` | 43 testes, 0 falhas | [94e3558](https://github.com/Miguelee11/testes-unitarios-api-estoque/commit/94e3558) |

**Falha observada no vermelho**, em CT01 e CT02, nas duas rotas:

```
java.lang.AssertionError: Status expected:<400> but was:<200>
```

## 4. Rastreabilidade

Testes em `BeerControllerTest.java`. Código alterado: `QuantityDTO.java`.

| CT | Teste |
|---|---|
| CT01, CT02, CT05, CT06 | `whenPATCHIsCalledToIncrementWithQuantityOutOfRangeThenBadRequestStatusIsReturned` |
| CT01, CT02, CT05, CT06 | `whenPATCHIsCalledToDecrementWithQuantityOutOfRangeThenBadRequestStatusIsReturned` |
| CT03, CT04 | `whenPATCHIsCalledToIncrementWithQuantityAtTheLimitsThenOKStatusIsReturned` |
| CT03, CT04 | `whenPATCHIsCalledToDecrementWithQuantityAtTheLimitsThenOKStatusIsReturned` |

## 5. Resultado

- **Comando:** `mvn clean test`
- **Total:** 43 testes, 43 passaram, 0 falharam
- **Fonte:** GitHub Actions: [vermelho](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50964673827), [verde](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50965122984) e [refatoração](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50965393456)

## 6. Decisões e limites

- **Validação na entrada da API:** a regra fica no `QuantityDTO`, junto do máximo que já existia. O `BeerService` não confere o mínimo por conta própria, então uma chamada interna com valor negativo ainda passaria.
- **Nomes em inglês:** seguem o padrão dos testes que já existiam no projeto.
- **Fora deste ciclo:** pela leitura do código, o cadastro de cerveja (`BeerDTO`) também não tem mínimo para `quantity` e `max`, nem impede um estoque inicial maior que o máximo. É candidato ao próximo ciclo.
