# Resultado dos testes

| Resultado | Total | Passaram | Falharam | Erros | Ignorados |
|---|---|---|---|---|---|
| ✅ **Aprovado** | 43 | 43 | 0 | 0 | 0 |

- **Data:** 22/12/2026, 00:47 (horário de Brasília)
- **Versão testada:** commit [f5b1d61](https://github.com/Miguelee11/testes-unitarios-api-estoque/commit/f5b1d61)
- **Ambiente:** GitHub Actions, Ubuntu, Java 14 (Zulu)
- **Comando:** `mvn -B -ntp clean test`
- **Registro original:** [execução nº 7](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50966095029)

> Este arquivo é o retrato dessa execução. O resultado da versão atual aparece no selo do [README](README.md).

## Por classe de teste

| Classe | Testes | Falhas | Tempo |
|---|---|---|---|
| `BeerstockApplicationTests` | 1 | 0 | 3,531 s |
| `BeerServiceTest` | 16 | 0 | 0,096 s |
| `BeerControllerTest` | 26 | 0 | 0,475 s |

## Limites da quantidade: antes e depois

Resultado dos casos do ciclo descrito no [TDD.md](TDD.md), iguais nas rotas de entrada e saída.

| CT | Quantidade | Esperado | Antes da correção | Depois da correção |
|---|---|---|---|---|
| CT01 | `-20` | 400 | ❌ Recebeu 200 | ✅ Passou |
| CT02 | `0` | 400 | ❌ Recebeu 200 | ✅ Passou |
| CT03 | `1` | 200 | ✅ Passou | ✅ Passou |
| CT04 | `100` | 200 | ✅ Passou | ✅ Passou |
| CT05 | `101` | 400 | ✅ Passou | ✅ Passou |
| CT06 | vazia | 400 | ✅ Passou | ✅ Passou |

Motivo da recusa registrado pela aplicação:

| Quantidade | Mensagem |
|---|---|
| `-20` e `0` | `must be greater than or equal to 1` |
| `101` | `must be less than or equal to 100` |
| vazia | `must not be null` |

## Histórico do ciclo

| Execução | Etapa | Testes | Falhas |
|---|---|---|---|
| [nº 1](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50960819360) | Antes do ciclo | 31 | 0 |
| [nº 3](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50964673827) | 🔴 Vermelho | 43 | 4 |
| [nº 4](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50965122984) | 🟢 Verde | 43 | 0 |
| [nº 5](https://github.com/Miguelee11/testes-unitarios-api-estoque/actions/runs/50965393456) | 🔵 Refatorar | 43 | 0 |

As 4 falhas da execução nº 3 são esperadas: provam que os testes detectam o defeito.

## Trecho do registro

Execução nº 7:

```
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.531 s - in one.digitalinnovation.beerstock.BeerstockApplicationTests
[INFO] Tests run: 16, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.096 s - in one.digitalinnovation.beerstock.service.BeerServiceTest
[INFO] Tests run: 26, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.475 s - in one.digitalinnovation.beerstock.controller.BeerControllerTest
[INFO] Tests run: 43, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
[INFO] Total time:  18.777 s
[INFO] Finished at: 2026-12-22T03:47:15Z
```

Execução nº 3, antes da correção:

```
java.lang.AssertionError: Status expected:<400> but was:<200>
[ERROR] Tests run: 43, Failures: 4, Errors: 0, Skipped: 0
```

## O que este resultado não cobre

- Os testes do serviço e do controller usam dependências simuladas. Eles não comprovam a gravação no banco.
- O cadastro de cerveja ainda não valida valores mínimos (ver a seção 6 do [TDD.md](TDD.md)).
