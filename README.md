# API-Rest-Biblioteca

Atividade Prática: API REST de Biblioteca.

API para cadastrar, consultar, emprestar e devolver livros, feita com Quarkus e PostgreSQL.

## Pré-requisitos

- Java 25 (JDK)
- Maven
- Docker

## Como executar

Execute os comandos na raiz do projeto.

### 1. Subir o banco

```bash
docker compose up -d
```

O PostgreSQL fica disponível na porta 5432. A tabela é criada automaticamente quando a aplicação inicia.

### 2. Subir a aplicação

```bash
mvn quarkus:dev
```

A API fica disponível em `http://localhost:8080`, e o Swagger em <http://localhost:8080/q/swagger-ui/>.

### Parar

Encerre a aplicação com `Ctrl+C` e o banco com:

```bash
docker compose down
```

Os dados são mantidos. Para apagá-los também, use `docker compose down -v`.

## Endpoints

| Método | URL | Descrição | Sucesso | Erros |
|---|---|---|---|---|
| GET | `/livros` | Lista todos os livros | 200 | |
| GET | `/livros?autor={autor}` | Lista os livros de um autor (aceita parte do nome) | 200 | 404 |
| GET | `/livros/{id}` | Busca um livro | 200 | 404 |
| POST | `/livros` | Cadastra um livro | 201 | 400, 409 |
| PUT | `/livros/{id}` | Atualiza um livro | 200 | 400, 404, 409 |
| DELETE | `/livros/{id}` | Remove um livro | 204 | 404 |
| POST | `/livros/{id}/emprestar` | Empresta um livro disponível | 200 | 404, 409 |
| POST | `/livros/{id}/devolver` | Devolve um livro emprestado | 200 | 404, 409 |

Significado dos erros:

- **400**: dados inválidos. Todos os campos são obrigatórios, o `isbn` deve ter 13 caracteres e o `anoPublicacao` deve ser a partir de 1500.
- **404**: livro não encontrado.
- **409**: ISBN já cadastrado, livro já emprestado (ao emprestar) ou livro não emprestado (ao devolver).

## Exemplos com curl

Os exemplos usam a sintaxe do Bash. No Windows, execute-os no Git Bash.

### Cadastrar um livro

```bash
curl -i -X POST http://localhost:8080/livros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "O Hobbit",
    "autor": "J. R. R. Tolkien",
    "isbn": "9788595084742",
    "anoPublicacao": 1937
  }'
```

Resposta (201):

```json
{
  "id": 1,
  "titulo": "O Hobbit",
  "autor": "J. R. R. Tolkien",
  "isbn": "9788595084742",
  "anoPublicacao": 1937,
  "disponivel": true
}
```

Nos próximos exemplos, troque o `1` da URL pelo `id` retornado no cadastro.

### Emprestar um livro

```bash
curl -i -X POST http://localhost:8080/livros/1/emprestar
```

A resposta (200) traz o livro com `"disponivel": false`. Se ele já estiver emprestado, a resposta é 409:

```json
{
  "title": "Conflict",
  "status": 409,
  "message": "Livro já está emprestado."
}
```

### Devolver um livro

```bash
curl -i -X POST http://localhost:8080/livros/1/devolver
```

A resposta (200) traz o livro com `"disponivel": true`. Se ele não estiver emprestado, a resposta é 409:

```json
{
  "title": "Conflict",
  "status": 409,
  "message": "Livro não está emprestado."
}
```
