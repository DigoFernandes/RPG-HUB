# Arquitetura

## Decisões (por que assim?)
### 1) Modelagem genérica com JSONB
**Decisão:** armazenar os dados das fichas em um campo `jsonb` (`EntityInstance.data`) e validar no back-end com base em `FieldDefinition`.

**Motivo:** evita complexidade de EAV e permite evoluir o schema de forma incremental.

**Trade-offs:**
- Pro: flexível, rápido para iterar, schema dinâmico sem migração a cada novo campo.
- Contra: filtros avançados em SQL são mais chatos; dá para mitigar com índices JSONB e endpoints de busca específicos no futuro.

### 2) Progressão do projeto
- MVP sem autenticação para ganhar velocidade e reduzir atrito.
- v1 adiciona JWT/ownership para ficar “produto”.
- v2 adiciona versionamento, import/export e histórico.

## Camadas (padrão Spring)
- `controller` (API REST)
- `service` (regras de negócio)
- `repository` (persistência)
- `domain` (entidades e enums)
- `dto` (requests/responses)
- `config` (OpenAPI, security, etc)

## Banco de dados
- PostgreSQL
- Migrações com Flyway desde o início

## Observabilidade (futuro)
- Logs estruturados (JSON) quando fizer sentido
- Micrometer + Prometheus (opcional)