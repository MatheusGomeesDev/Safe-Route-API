# Arquitetura

## Multi-módulo Maven

O backend é dividido em 3 módulos com dependência unidirecional:

```
api → persistence → commons
```

| Módulo | Responsabilidade |
|---|---|
| **commons** | Exceções, DTOs, enums e utilitários compartilhados |
| **persistence** | Entidades JPA, converters e listeners |
| **api** | Controllers, services e configuração Spring Boot (ponto de entrada da aplicação) |

Pacote base em todos os módulos: `com.saferoute.api`.

## Convenção de camada dentro de `api`

Cada feature vive em `com.saferoute.api.business.<feature>` e concentra `Controller`, `Service` e (quando necessário) `Repository` + `RepositoryCustom` + `RepositoryImpl` daquela feature.
