# Validação do JSONB (EntityInstance.data)

## Objetivo
Garantir que `EntityInstance.data` respeita o schema definido em `FieldDefinition` para o `EntityType`.

## Regras (MVP)
Para cada `FieldDefinition` do EntityType:

1. **Required**
- Se `required=true`, a chave `key` deve existir em `data` e não pode ser `null`.

2. **Tipos**
- TEXT: valor deve ser string
- NUMBER: valor deve ser number (inteiro ou decimal)
- BOOLEAN: valor deve ser boolean
- ENUM: valor deve ser string e deve estar em `enumValues`

3. **Limites numéricos**
- Se NUMBER e `numberMin` definido: valor >= min
- Se NUMBER e `numberMax` definido: valor <= max

4. **Chaves extras**
- MVP: permitir chaves extras (para não bloquear evolução).
- v1/v2: adicionar modo "strict" opcional no System ou EntityType.

## Erros recomendados
- Retornar lista de violações:
    - `fieldKey`
    - `message`
    - `expectedType` (opcional)
    - `receivedValue` (opcional)

Exemplo:
```json
{
  "error": "VALIDATION_ERROR",
  "violations": [
    { "fieldKey": "strength", "message": "must be <= 20" },
    { "fieldKey": "class", "message": "must be one of: Guerreiro, Mago" }
  ]
}
```