# Todo API

A Spring Boot REST API for managing a to-do list backed by MySQL. It supports creating, updating, deleting, listing, and searching tasks. Marking a task complete records the completion time, and reopening it clears that timestamp.

## Tech stack

| Technology | Role |
| --- | --- |
| Java 17 and Spring Boot 4.0.0 | Application runtime and configuration |
| Spring MVC and Jakarta Validation | REST endpoints and request validation |
| Spring Data JPA and Hibernate | Task persistence and substring search |
| MySQL and Connector/J | Database and JDBC driver |
| Maven Wrapper and Lombok | Build tooling and generated Java boilerplate |

## Getting started

Install a Java 17 JDK and start a MySQL server. The repository includes Maven Wrapper scripts for Windows, macOS, and Linux.

```bash
git clone https://github.com/borseom34/todo-spring-boot-project.git
cd todo-spring-boot-project
```

Create the database in MySQL and use a MySQL account with permission to read, write, and update the schema.

```sql
CREATE DATABASE IF NOT EXISTS practice;
```

Set the connection details in your terminal. Replace the example username and password with your local MySQL credentials. Hibernate is configured to update the tables in the existing database on startup.

**macOS / Linux**

```bash
export SPRING_DATASOURCE_URL='jdbc:mysql://localhost:3306/practice'
export SPRING_DATASOURCE_USERNAME='your_mysql_user'
export SPRING_DATASOURCE_PASSWORD='your_mysql_password'
bash ./mvnw spring-boot:run
```

**Windows PowerShell**

```powershell
$env:SPRING_DATASOURCE_URL = 'jdbc:mysql://localhost:3306/practice'
$env:SPRING_DATASOURCE_USERNAME = 'your_mysql_user'
$env:SPRING_DATASOURCE_PASSWORD = 'your_mysql_password'
.\mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080` by default.

## API reference

| Method | Endpoint | Input | Success response |
| --- | --- | --- | --- |
| `POST` | `/api/todo/edit/` | JSON body with `tasks` | `200 OK` with a creation message and timestamp |
| `GET` | `/api/todo/view` | None | `200 OK` with a JSON array of tasks |
| `GET` | `/api/todo/view/{keyword}` | URL-encoded keyword in the path | `200 OK` with tasks whose text contains the keyword |
| `PUT` | `/api/todo/edit/edit` | JSON body with the task ID and replacement fields | `200 OK` with an update message and timestamp |
| `PUT` | `/api/todo/view/isComplete?id={id}` | Task ID in the `id` query parameter | `200 OK` with the resulting completion state as a message |
| `DELETE` | `/api/todo/edit/remove` | Task ID in the `id` request header | `200 OK` with `Deleted` |

Use `Content-Type: application/json` for create and update requests. The create route includes a trailing slash. The `tasks` field must be present and non-empty.

### Try the API

Create a task and list the stored tasks. These examples use Bash syntax for `curl` and can also be imported into Postman.

```bash
curl -X POST 'http://localhost:8080/api/todo/edit/' \
  -H 'Content-Type: application/json' \
  -d '{"tasks":"Write the project README"}'

curl 'http://localhost:8080/api/todo/view'
```

Example list response:

```json
[
  {
    "id": 1,
    "tasks": "Write the project README",
    "completed": false,
    "whenCompleted": null
  }
]
```

Use the ID from your list response in place of `1` below. The update saves the submitted task fields, so include `completed` and `whenCompleted` with their current values if you only want to change the task text. The completion endpoint toggles state on each call.

```bash
curl 'http://localhost:8080/api/todo/view/README'

curl -X PUT 'http://localhost:8080/api/todo/edit/edit' \
  -H 'Content-Type: application/json' \
