# MiniBank

**MiniBank** — микросервисное приложение для управления пользователями и банковскими счетами. Учебный пет-проект, демонстрирующий навыки построения отказоустойчивых систем с CI/CD и Blue-Green Deployment.

## 🏗 Архитектура

Проект реализован как **multi-module** приложение (микросервисный подход):
- **gateway** — прикладной балансировщик (Spring Cloud Gateway) + проверка JWT (Keycloak).
- **user-service** — CRUD для пользователей (ФИО, username, email).
- **account-service** — CRUD для счетов (20-значный номер, баланс).
- **Nginx** — внешний балансировщик для Blue-Green Deployment.

## 🛠 Стек технологий

- **Java 21**
- **Spring Boot 3.3.2**
- **Spring Cloud Gateway** (маршрутизация)
- **Spring Data JPA / Hibernate**
- **PostgreSQL 16**
- **Keycloak 24** (OAuth2 / OIDC)
- **Nginx** (Blue-Green)
- **Docker / Docker Compose**
- **GitHub Actions** (CI/CD)
- **JUnit 5, Mockito, AssertJ** (тесты)
- **Lombok**

## 📋 Функциональность

- **Пользователи:** создание, обновление, получение, удаление.
- **Счета:** создание (20-значный номер), получение списка счетов пользователя, обновление баланса, удаление.
- **Аутентификация:** JWT-токены выдаются Keycloak. Gateway проверяет их на каждом запросе.
- **Feature Toggles:** включение/выключение создания/обновления пользователей и счетов без пересборки.
- **Blue-Green Deployment:** переключение трафика между `gateway-blue` и `gateway-green` через Nginx без простоя.
- **CI/CD:** автоматическая сборка, тесты и пуш Docker-образов в Docker Hub при пуше в `develop`/`main`.

## 🚀 Как запустить

### 1. Инфраструктура (база, Keycloak, сервисы)

docker-compose up -d

### 2. Инфраструктура (база, Keycloak, сервисы)

docker-compose -f docker-compose.prod.yml up -d

### 3. Проверка

- Keycloak: `http://localhost:8081` (admin / admin).
- Nginx (точка входа): `http://localhost`.
- Получи JWT-токен в Postman:
    - **POST** `http://localhost:8081/realms/minibank/protocol/openid-connect/token`
    - **Body** (`x-www-form-urlencoded`): `client_id=minibank-gateway`, `username=testuser`, `password=password`, `grant_type=password`, `client_secret=<твой_секрет>`.
- Проверь API (с Bearer Token):
    - `GET http://localhost/users/1`
    - `GET http://localhost/accounts/user/1`
 
## 🔄 Blue-Green Deployment

Скрипт `deploy-blue-green.sh` переключает трафик между двумя версиями Gateway:
`./deploy-blue-green.sh`

## Как это работает:

- **Nginx по умолчанию направляет трафик на gateway-blue.**
- **Новая версия разворачивается на gateway-green.**
- **Скрипт меняет nginx.conf и перезагружает Nginx.**
- **Трафик идёт на gateway-green. При проблемах — скрипт возвращает всё на blue.**

## Тестирование

- **JUnit 5 + Mockito: Unit-тесты для UserService и AccountService.**
- **GitHub Actions: автоматический запуск тестов при каждом пуше.**
- **Postman: проверка всех эндпоинтов (коллекция в папке postman/).**
