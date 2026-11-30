# Менеджер задач (Java)

[![hexlet-check](https://github.com/mkalnin/java-project-99/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/mkalnin/java-project-99/actions)
[![Java CI](https://github.com/mkalnin/java-project-99/actions/workflows/ci.yaml/badge.svg)](https://github.com/mkalnin/java-project-99/actions/workflows/ci.yaml)

На практике узнаете про проектирование баз данных, связи между сущностями, PaaS, ORM, мониторинг ошибок, Swagger, фреймворк Spring.

Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://files.hexlet.app/a/xg6yxv

## Демо

Приложение развёрнуто на Render: https://java-project-99-1-voql.onrender.com/welcome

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
docker run -p 8080:10000 app
```

После запуска приложение доступно по адресу http://localhost:8080/welcome

## Деплой на Render

Приложение разворачивается как **Web Service** с Docker-окружением:

1. В [Render Dashboard](https://dashboard.render.com/) → **New → Web Service** → подключите GitHub-репозиторий.
2. Настройки сервиса:
   - **Language**: `Docker`
   - **Dockerfile Path**: `./Dockerfile`
   - **Branch**: `main`
   - **Instance Type**: `Free`
3. Нажмите **Deploy Web Service**. Render соберёт образ по `Dockerfile` и запустит приложение.
4. Приложение слушает порт из переменной окружения `PORT` (по умолчанию `10000`), которую Render задаёт автоматически.
5. После деплоя страница доступна по адресу `https://<имя-сервиса>.onrender.com/welcome`.

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
