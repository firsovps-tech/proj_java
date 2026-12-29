# Java домашние задания

Проект рассчитан на Java 17+ и Maven. Домашнее задание №1 (`StrangeCollection.java`) приложено без изменений.
Остальные задания разнесены по модулям.

## Структура
- `homework-01-existing` — уже выполненное задание 1 (исходный файл сохранён как есть).
- `homework-02-files` — копирование файлов, каталог, статистика текста, uppercase echo server.
- `homework-03-threads` — потоки, synchronized counter, сумма через Callable/Future, сервер с пулом.
- `spring-demo4` — регистрация пользователей через PasswordEncoder и HTTP Basic.
- `spring-demo5` — ADMIN endpoint и доступ владельца к профилю.
- `spring-demo7` — JWT с истечением через 30 секунд.

## Открытие в IntelliJ IDEA
Открой корневой `pom.xml` как Maven-проект. Установи Project SDK = 17 или новее.
Дождись импорта Maven.

## Тесты
Из корня проекта:
```bash
mvn test
```

## Запуск отдельных программ
Через IntelliJ открой нужный класс с `main` и нажми Run.
- `TextStatistics`
- `FileCopy`
- `DirectoryReport`
- `UppercaseEchoServer` (порт 5000)
- `FirstThreads`
- `SynchronizedCounter`
- `ParallelSum` (перебирает миллиард чисел; может выполняться заметное время)
- `ThreadPoolClientServer` (порт 5001)

## Запуск Spring приложений
Из корня:
```bash
mvn -pl spring-demo4 spring-boot:run
mvn -pl spring-demo5 spring-boot:run
mvn -pl spring-demo7 spring-boot:run
```
Порты: demo4 — 8084, demo5 — 8085, demo7 — 8087.

### demo4
HTTP Basic:
- anna / anna123
- bob / bob123
- kate / kate123
`MyUserDetailsService.register(login, password)` хеширует пароль BCrypt и сохраняет пользователя в памяти.

### demo5
HTTP Basic:
- anna / anna123 — USER
- kate / kate123 — USER, ADMIN

Проверка:
```bash
curl -i http://localhost:8085/api/secret
curl -i -u anna:anna123 http://localhost:8085/api/secret
curl -i -u kate:kate123 http://localhost:8085/api/secret
curl -i -u anna:anna123 http://localhost:8085/api/profile/anna
curl -i -u anna:anna123 http://localhost:8085/api/profile/kate
```

### demo7
Получить токен:
```bash
curl -X POST "http://localhost:8087/auth/token?login=student"
```
Скопировать значение `token`, затем:
```bash
curl -i -H "Authorization: Bearer TOKEN" http://localhost:8087/api/hello
```
Токен действителен 30 секунд. Для проверки отправляй запросы с тем же токеном каждые 10 секунд.

## Важно
Это самостоятельные учебные демо-проекты по описанию заданий, а не точные модификации преподавательских `demo4/demo5/demo7`, поскольку их исходники не были приложены. Секрет JWT в `application.properties` предназначен только для локального учебного запуска.
