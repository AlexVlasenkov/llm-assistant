# llm-assistant

сервис LLM-агента (чат-ассистент для получения данных quarkus docs)

## tested with

### вопрос из базы

```
$body = @{ question = "Как создать новый проект Quarkus через Maven?" } | ConvertTo-Json
Invoke-WebRequest -Uri http://localhost:8080/api/chat `
  -Method Post `
  -ContentType "application/json" `
  -Body $body `
  -UseBasicParsing `
  | Select-Object -ExpandProperty Content
```

### требования к проекту Quarkus

```
$body = @{ question = "Какие требования к версии Java для Quarkus?" } | ConvertTo-Json
Invoke-WebRequest -Uri http://localhost:8080/api/chat `
  -Method Post `
  -ContentType "application/json" `
  -Body $body `
  -UseBasicParsing `
  | Select-Object -ExpandProperty Content
```

### вопрос не из базы
```
$body = @{ question = "Как настроить PostgreSQL в Quarkus?" } | ConvertTo-Json
Invoke-WebRequest -Uri http://localhost:8080/api/chat `
  -Method Post `
  -ContentType "application/json" `
  -Body $body `
  -UseBasicParsing `
  | Select-Object -ExpandProperty Content
```

### пустой вопрос
```
$body = @{ question = "" } | ConvertTo-Json
Invoke-WebRequest -Uri http://localhost:8080/api/chat `
  -Method Post `
  -ContentType "application/json" `
  -Body $body `
  -UseBasicParsing `
  | Select-Object -ExpandProperty Content
```