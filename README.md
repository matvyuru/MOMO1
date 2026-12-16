# Библиотека — приложение Jakarta EE

Практическая работа №1. Приложение с типовой трёхслойной архитектурой Jakarta EE.

## Предметная область

«Библиотека»: учёт авторов и книг. Связь «один ко многим» — один автор может написать несколько книг.

## Технологии

- **Jakarta EE 10** (JPA, EJB, JSF)
- **GlassFish 7** — сервер приложений
- **PostgreSQL** — реляционная СУБД
- **Maven** — сборка проекта
- **JSF (Facelets)** — слой представления

## Архитектура

| Слой | Пакет / файлы | Описание |
|---|---|---|
| Данные | `com.example.library.entity` (`Author`, `Book`) | JPA-сущности |
| Логика | `com.example.library.ejb` (`LibraryBean`) | Сессионный EJB (`@Stateless`), CRUD |
| Представление | `com.example.library.web` (`LibraryView`), `webapp/*.xhtml` | JSF-страницы и backing bean |

## База данных

Скрипт создания и заполнения: `src/main/resources/schema.sql`.

JNDI-ресурс: `jdbc/library` (пул `libraryPool`).

## Сборка и развёртывание

Сборка WAR:

```bash
mvn clean package
Развёртывание через консоль asadmin (не через IDE):

bash
~/glassfish7/bin/asadmin --port 4849 deploy target/library-app.war
Приложение доступно по адресу:

text
http://localhost:8080/library-app/
Консоль администратора GlassFish:

text
http://localhost:4849
Функциональность
Просмотр списка авторов и книг

Добавление авторов и книг

Редактирование авторов и книг

Удаление авторов и книг (при удалении автора его книги удаляются каскадно)

Автоматическая генерация ISBN при добавлении книги
