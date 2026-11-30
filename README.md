# Менеджер задач (Java)

[![hexlet-check](https://github.com/mkalnin/java-project-99/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/mkalnin/java-project-99/actions)
[![Java CI](https://github.com/mkalnin/java-project-99/actions/workflows/ci.yaml/badge.svg)](https://github.com/mkalnin/java-project-99/actions/workflows/ci.yaml)

На практике узнаете про проектирование баз данных, связи между сущностями, PaaS, ORM, мониторинг ошибок, Swagger, фреймворк Spring.

Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://files.hexlet.app/a/xg6yxv

## Демо

Приложение развёрнуто на Render: https://java-project-99.onrender.com/welcome

## Стек

- Java 21
- Spring Boot
- Gradle
- Checkstyle, Spotless (google-java-format), JaCoCo

## Установка

```bash
git clone https://github.com/mkalnin/java-project-99.git
cd java-project-99/app
make setup
```

## Использование

```bash
cd app
make setup   # зависимости, сборка приложения
make test    # запуск тестов
make lint    # checkstyle + spotless
make lint-fix # автоформатирование
```

## Запуск через Docker

```bash
docker build -t app .
docker run -p 8080:8080 app
```

После запуска приложение доступно по адресу http://localhost:8080/welcome

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
