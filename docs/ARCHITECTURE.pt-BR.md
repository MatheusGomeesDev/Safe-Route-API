# Arquitetura

[English](ARCHITECTURE.md) · [Português](ARCHITECTURE.pt-BR.md)

## Multi-módulo Maven

O backend é dividido em 3 módulos com dependência unidirecional:

```
api → persistence → commons
```

| Módulo | Responsabilidade |
|---|---|
| **commons** | Exceções, DTOs, enums e a interface `EntityConverter`, compartilhados entre os módulos |
| **persistence** | Entidades JPA (`model`) |
| **api** | Controllers, services, repositórios, converters e configuração do Spring Boot (ponto de entrada da aplicação) |

Pacote base em todos os módulos: `com.saferoute.api`.

## Convenção de camada dentro de `api`

Cada funcionalidade fica em `com.saferoute.api.business.<funcionalidade>` e concentra o `Controller`,
o `Service`, o `EntityConverter` e, quando necessário, o trio `Repository` + `RepositoryCustom` +
`RepositoryImpl` daquela funcionalidade.
