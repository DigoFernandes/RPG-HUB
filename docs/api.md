# API (MVP)

## Convenções
- REST JSON
- IDs como UUID
- Erros retornam um modelo consistente (ver `docs/conventions.md`)

## Endpoints (MVP)

### Systems
- `POST /systems` cria system
- `GET /systems` lista systems
- `GET /systems/{systemId}` detalha system
- `PUT /systems/{systemId}` atualiza
- `DELETE /systems/{systemId}` remove (opcional: bloquear se tiver campanhas)

**POST /systems (request)**
```json
{ "name": "Meu d20", "description": "Sistema caseiro" }
```

### Entity Types
- `POST /systems/{systemId}/entity-types`
- `GET /systems/{systemId}/entity-types`
- `GET /entity-types/{entityTypeId}`
- `PUT /entity-types/{entityTypeId}`
- `DELETE /entity-types/{entityTypeId}`

### Field Definitions
- `POST /entity-types/{entityTypeId}/fields`
- `GET /entity-types/{entityTypeId}/fields`
- `PUT /fields/{fieldId}`
- `DELETE /fields/{fieldId}`

**POST /entity-types/{id}/fields (request)**
```json
{
  "key": "strength",
  "label": "Força",
  "fieldType": "NUMBER",
  "required": true,
  "numberMin": 0,
  "numberMax": 20
}
```

### Schema endpoint (para front-end futuro)
- `GET /entity-types/{entityTypeId}/schema`

**GET /entity-types/{entityTypeId}/schema (response)**
Retorna os `FieldDefinition` ordenados (ordem pode ser adicionada depois).

### Campaigns
- `POST /campaigns`
- `GET /campaigns`
- `GET /campaigns/{campaignId}`
- `PUT /campaigns/{campaignId}`
- `DELETE /campaigns/{campaignId}`

**POST /campaigns (request)**
```json
{ "name": "Mesa de Sexta", "systemId": "uuid-do-system" }
```

### Entity Instances
- `POST /campaigns/{campaignId}/entities`
- `GET /campaigns/{campaignId}/entities`
- `GET /entities/{entityId}`
- `PUT /entities/{entityId}`
- `DELETE /entities/{entityId}`

**POST /campaigns/{campaignId}/entities (request)**
```json
{
  "entityTypeId": "uuid-do-entityType",
  "name": "Thorin",
  "data": {
    "strength": 18,
    "class": "Guerreiro"
  }
}
```

## Status codes (sugestão)
- 200/201: sucesso
- 400: validação/payload inválido
- 404: recurso não encontrado
- 409: conflito (ex.: key duplicada)