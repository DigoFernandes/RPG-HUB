# Roadmap e Backlog

## Etapa 0 — Fundação (1–2 dias)
- [X] Criar Spring Boot (Java 21)
- [ ] Postgres + JPA
- [ ] Flyway com migração inicial
- [ ] Swagger (springdoc)
- [ ] Modelo padrão de erro

## MVP — Modelagem + Campanhas + Entidades (3–7 dias)
### Épico: Systems
- [ ] CRUD System
- [ ] CRUD EntityType (por System)
- [ ] CRUD FieldDefinition (por EntityType)

### Épico: Campaigns
- [ ] CRUD Campaign (aponta para System)

### Épico: Entity Instances
- [ ] CRUD EntityInstance (JSONB)
- [ ] Validação do `data` baseado em FieldDefinition
- [ ] Endpoint `/entity-types/{id}/schema`

## v1 — Auth + Permissões (1–2 semanas)
- [ ] Cadastro/login (JWT)
- [ ] Ownership em System/Campaign
- [ ] Membership de Campaign (GM/PLAYER)
- [ ] Proteger endpoints

## v2 — Robustez e features de produto
- [ ] Versionamento de System
- [ ] Import/export JSON
- [ ] Event log (histórico de alterações)
- [ ] Campos avançados (LIST/OBJECT)
- [ ] Busca/filtros
- [ ] Testcontainers + CI