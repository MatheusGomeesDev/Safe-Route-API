# Architecture

[English](ARCHITECTURE.md) · [Português](ARCHITECTURE.pt-BR.md)

## Maven multi-module

The backend is split into 3 modules with one-way dependencies:

```
api → persistence → commons
```

| Module | Responsibility |
|---|---|
| **commons** | Exceptions, DTOs, enums and the `EntityConverter` interface, shared across modules |
| **persistence** | JPA entities (`model`) |
| **api** | Controllers, services, repositories, converters and Spring Boot configuration (application entry point) |

Base package in every module: `com.saferoute.api`.

## Layering inside `api`

Each feature lives in `com.saferoute.api.business.<feature>` and holds that feature's `Controller`,
`Service`, `EntityConverter` and, when needed, the `Repository` + `RepositoryCustom` +
`RepositoryImpl` trio.
