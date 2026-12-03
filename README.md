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
- Spring Data JPA (Hibernate)
- H2 (разработка), PostgreSQL (продакшен)
- Gradle
- Checkstyle, Spotless (google-java-format), JaCoCo

## Конфигурация

Настройки разделены по профилям Spring:

- `application.yml` — общие настройки (JPA, `ddl-auto: update`, порт).
- `application-dev.yml` — профиль `dev`: H2 в памяти и веб-консоль H2 по адресу `/h2-console`.
- `application-prod.yml` — профиль `prod`: подключение к PostgreSQL через переменные окружения
  `JDBC_DATABASE_URL`, `JDBC_DATABASE_USERNAME`, `JDBC_DATABASE_PASSWORD`.

По умолчанию активен профиль `dev`. Для запуска с другим профилем задайте переменную
`SPRING_PROFILES_ACTIVE` (например, `SPRING_PROFILES_ACTIVE=prod`).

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

## API

При старте приложения создаётся администратор: `hexlet@example.com` / `qwerty`.

Пользователи:

| Метод | Путь | Описание |
|-------|------|----------|
| `GET` | `/api/users` | Список пользователей |
| `GET` | `/api/users/{id}` | Пользователь по идентификатору |
| `POST` | `/api/users` | Создание пользователя |
| `PUT` | `/api/users/{id}` | Частичное обновление пользователя |
| `DELETE` | `/api/users/{id}` | Удаление пользователя |

Пароль хранится в базе в виде BCrypt-хеша и никогда не возвращается в ответах API.
Невалидные данные возвращают статус `400`, отсутствующий пользователь — `404`.

## Запуск через Docker

```bash
docker build -t app .
docker run -p 8080:10000 app
```

После запуска приложение доступно по адресу http://localhost:8080/welcome

## Деплой на Render

Приложение разворачивается как **Web Service** с Docker-окружением и базой данных **PostgreSQL**:

1. В [Render Dashboard](https://dashboard.render.com/) → **New → Postgres** → создайте базу данных.
2. В [Render Dashboard](https://dashboard.render.com/) → **New → Web Service** → подключите GitHub-репозиторий.
3. Настройки сервиса:
   - **Language**: `Docker`
   - **Dockerfile Path**: `./Dockerfile`
   - **Branch**: `main`
   - **Instance Type**: `Free`
4. В разделе **Environment** веб-сервиса добавьте переменные окружения из созданной базы данных:
   - `JDBC_DATABASE_URL` — внутренний JDBC-адрес базы (Internal Database URL).
   - `JDBC_DATABASE_USERNAME` — имя пользователя базы.
   - `JDBC_DATABASE_PASSWORD` — пароль базы.
   - `SPRING_PROFILES_ACTIVE` — `prod`.
5. Нажмите **Deploy Web Service**. Render соберёт образ по `Dockerfile` и запустит приложение.
6. Приложение слушает порт из переменной окружения `PORT` (по умолчанию `10000`), которую Render задаёт автоматически.
7. После деплоя страница доступна по адресу `https://<имя-сервиса>.onrender.com/welcome`.

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
