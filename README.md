# Task Management API - Spring Boot 

## 📋 **Endpoints**

### 🔓 **Autenticação** (Públicos)

| Método | Endpoint             | Descrição    | Status Esperados    |
|--------|----------------------|--------------|---------------------|
| `POST` | `/api/auth/register` | Cria usuário | `201`, `400`, `409` |
| `POST` | `/api/auth/login`    | Gera JWT     | `200`, `401`        |
| `POST` | `/api/auth/refresh`  | Renova token | `200`, `401`        |

### 👤 **Usuários** (ADMIN apenas)

| Método   | Endpoint                    | Descrição      | Status Esperados    |
|----------|-----------------------------|----------------|---------------------|
| `GET`    | `/api/users?page=0&size=10` | Lista paginada | `200`, `403`        |
| `GET`    | `/api/users/{id}`           | Detalhes       | `200`, `403`, `404` |
| `PATCH`  | `/api/users/{id}/role`      | Altera role    | `200`, `403`, `404` |

### 📋 **Tarefas**

| Método   | Endpoint                    | Descrição            | Status Esperados           |
|----------|-----------------------------|----------------------|----------------------------|
| `POST`   | `/api/tasks`                | Cria (owner=usuário) | `201`, `400`, `401`        |
| `GET`    | `/api/tasks/my?status=TODO` | Minhas tarefas       | `200`, `401`               |
| `GET`    | `/api/tasks?page=0`         | Todas (ADMIN)        | `200`, `401`, `403`        |
| `GET`    | `/api/tasks/{id}`           | Detalhes             | `200`, `401`, `403`, `404` |
| `PUT`    | `/api/tasks/{id}`           | Atualiza completa    | `200`, `401`, `403`, `404` |
| `PATCH`  | `/api/tasks/{id}/status`    | Só status            | `200`, `401`, `403`, `404` |
| `DELETE` | `/api/tasks/{id}`           | Remove               | `204`, `401`, `403`, `404` |


