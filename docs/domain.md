# Domínio (Entidades)

## Visão geral
O sistema permite que usuários criem "Sistemas" com tipos de entidades e campos. Campanhas usam um sistema. Entidades (personagens etc.) são instâncias com dados em JSON.

## Entidades (MVP)

### System
Representa um template/modelo de RPG criado pelo usuário.
- `id: UUID`
- `name: string`
- `description: string?`
- (v1) `ownerId: UUID`
- `createdAt`, `updatedAt`

### EntityType
Tipo de entidade dentro de um System.
Ex.: Personagem, NPC, Item.
- `id: UUID`
- `systemId: UUID`
- `name: string`
- `description: string?`

### FieldDefinition
Define um campo dentro de um EntityType.
- `id: UUID`
- `entityTypeId: UUID`
- `key: string` (identificador estável, ex.: "strength")
- `label: string` (ex.: "Força")
- `fieldType: enum` (TEXT, NUMBER, BOOLEAN, ENUM)
- `required: boolean`
- `numberMin: double?`
- `numberMax: double?`
- `enumValues: string[]?`
- `defaultValue: any?` (opcional)

Regras para `key`:
- único por `entityTypeId`
- recomendado: snake_case ou camelCase
- não pode ter espaços

### Campaign
Mesa/campanha que usa um System.
- `id: UUID`
- `systemId: UUID`
- `name: string`
- `description: string?`
- (v1) `ownerId: UUID`

### EntityInstance
Instância real (um personagem, um NPC etc.) dentro de uma campanha.
- `id: UUID`
- `campaignId: UUID`
- `entityTypeId: UUID` (deve pertencer ao `systemId` da campanha)
- `name: string`
- `data: jsonb` (objeto JSON com chaves = FieldDefinition.key)

## Relacionamentos
- System 1—N EntityType
- EntityType 1—N FieldDefinition
- System 1—N Campaign
- Campaign 1—N EntityInstance

## Regras de integridade (MVP)
1. `EntityType.systemId` deve existir.
2. `FieldDefinition.entityTypeId` deve existir.
3. `Campaign.systemId` deve existir.
4. `EntityInstance.campaignId` e `entityTypeId` devem existir.
5. `EntityInstance.entityTypeId` deve pertencer ao mesmo `systemId` da campanha.