# Task Manager

Веб-приложение для управления задачами с разграничением прав доступа (USER / ADMIN), аутентификацией через форму и JWT токены.

## Стек технологий

- **Java 21**
- **Spring Boot 3.4.5**
- **Spring Security** — аутентификация (form login + JWT)
- **Spring Data JPA** — работа с базой данных
- **PostgreSQL** — база данных
- **Thymeleaf** — шаблонизатор для веб-интерфейса
- **Lombok** — генерация boilerplate кода
- **JJWT 0.12.6** — генерация и валидация JWT токенов
- **Docker** — контейнеризация приложения

---

## Структура проекта

```
src/main/java/com/example/TaskManager1/
├── Config/
│   └── SecurityConfig.java        # Настройка Spring Security
├── Controller/
│   ├── AuthController.java        # Регистрация, логин (веб + REST)
│   ├── TaskController.java        # Управление задачами
│   └── PersonController.java      # Управление пользователями
├── DTO/
│   ├── AuthRequest.java           # Запрос на JWT логин
│   ├── AuthResponse.java          # Ответ с JWT токеном
│   └── TaskDTO.java               # DTO для задачи
├── Enum/
│   ├── Role.java                  # ROLE_USER, ROLE_ADMIN
│   └── Status.java                # NEW, IN_PROGRESS, DONE
├── Model/
│   ├── Person.java                # Пользователь
│   ├── Task.java                  # Задача
│   └── AdminInitializer.java      # Создание admin при старте
├── Repo/
│   ├── PersonRepository.java
│   └── TaskRepository.java
├── Security/
│   ├── PersonDetails.java         # UserDetails обёртка
│   └── JwtRequestFilter.java      # Фильтр для JWT
├── Servise/
│   ├── PersonDetailsService.java
│   ├── RegistrationService.java
│   ├── TaskService.java / TaskServiceimpl.java
│   └── PersonService.java / PersonServiceImpl.java
└── Util/
    ├── JWTUtil.java               # Генерация и валидация токенов
    └── PersonValidator.java       # Валидация при регистрации
```

---

## Требования

- Java 21+
- Maven 3.8+
- PostgreSQL 13+
- Docker (опционально)

---

## Локальный запуск

### 1. Клонируй репозиторий

```bash
git clone https://github.com/Gamid2000000/Task-manager.git
cd Task-manager
```

### 2. Создай базу данных PostgreSQL

```sql
CREATE DATABASE postgres;
```

### 3. Настрой `application.properties`

Открой файл `src/main/resources/application.properties` и укажи свои данные:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=твой_пароль

jwt.secret=вставь_длинный_случайный_секрет_минимум_32_символа
```

### 4. Собери проект

```bash
./mvnw clean package -DskipTests
```

### 5. Запусти

```bash
java -jar target/TaskManager1-0.0.1-SNAPSHOT.jar
```

Приложение будет доступно по адресу: **http://localhost:8080**

---

## Запуск через Docker

### 1. Собери JAR

```bash
./mvnw clean package -DskipTests
```

### 2. Собери Docker образ

```bash
docker build -t task-manager .
```

### 3. Запусти контейнер

```bash
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/postgres \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=твой_пароль \
  -e JWT_SECRET=твой_секретный_ключ \
  task-manager
```

---

## Аутентификация

### Веб-интерфейс (форма)

| Маршрут | Описание |
|---|---|
| `GET /auth/login` | Страница входа |
| `GET /auth/registration` | Страница регистрации |
| `POST /auth/registration` | Регистрация нового пользователя |

### REST API (JWT)

**Получить токен:**

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "Gamid",
  "password": "1234"
}
```

**Ответ:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

**Использовать токен в запросах:**

```http
GET /tasks
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

Токен действителен **24 часа**.

---

## Функциональность

### Пользователь (ROLE_USER)
- Регистрация и вход
- Просмотр своих задач
- Создание задачи со статусом `NEW`, `IN_PROGRESS`, `DONE`
- Изменение статуса своих задач

### Администратор (ROLE_ADMIN)
- Все права пользователя
- Просмотр задач всех пользователей
- Изменение статуса любой задачи

Администратор создаётся автоматически при первом запуске приложения.

---

## Статусы задач

| Статус | Описание |
|---|---|
| `NEW` | Новая задача |
| `IN_PROGRESS` | В работе |
| `DONE` | Выполнена |

---

