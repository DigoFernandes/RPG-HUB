# Convenções

## Padrão de pacotes
- `...controller`
- `...service`
- `...repository`
- `...domain`
- `...dto`
- `...config`

## DTOs
- Requests e responses separados.
- Não expor entidades JPA diretamente.

## Erros (modelo simples recomendado)
Sugestão de payload:
```json
{
  "error": "SOME_ERROR_CODE",
  "message": "lore impsun dolor",
  "details": { }
}
```

## ID
- UUID para recursos principais.

## Datas
- ISO-8601 em UTC.