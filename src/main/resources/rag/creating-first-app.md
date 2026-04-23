# Создание первого приложения в Quarkus

## Обзор

Quarkus - это Kubernetes Native Java-фреймворк для написания приложений, оптимизированных для контейнеров и облачных сред.

Этот гайд описывает создание простого REST-приложения с нуля.

---

## Требования

- Java 17 или выше (рекомендуется Java 21)
- Maven 3.9.5+ или Gradle 8.5+
- Текстовый редактор или IDE (IntelliJ, VS Code)

---

## Создание проекта

### Через Maven (рекомендуемый способ)

```bash
mvn io.quarkus.platform:quarkus-maven-plugin:3.20.5:create \
    -DprojectGroupId=org.acme \
    -DprojectArtifactId=code-with-quarkus \
    -Dextensions="rest-jackson" \
    -DnoExamples