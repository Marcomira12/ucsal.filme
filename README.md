# Microserviço de Filme

Microserviço em Java com Spring Boot e Maven para cadastro de **Filmes** e suas **Sessões**.

## Entidades

- **Filme**: id, titulo, duracao
- **Sessao**: id, dataHora, sala

Um filme pode ter várias sessões, e uma sessão pertence a um único filme.

## Tecnologias

Java 21, Maven, Spring Boot (Spring Web, Spring Data JPA, DevTools), Lombok e banco H2 em memória.

## Como rodar

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.
Console do H2: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:filmesdb`, usuário `sa`, sem senha).

## Endpoints

| Método | Rota                   | Descrição                  |
|--------|------------------------|----------------------------|
| GET    | /filmes                | Lista os filmes            |
| GET    | /filmes/{id}           | Busca um filme             |
| GET    | /filmes/{id}/sessoes   | Lista as sessões do filme  |
| POST   | /filmes                | Cria um filme              |
| PUT    | /filmes/{id}           | Atualiza um filme          |
| DELETE | /filmes/{id}           | Remove um filme            |
| GET    | /sessoes               | Lista as sessões           |
| GET    | /sessoes/{id}          | Busca uma sessão           |
| POST   | /sessoes               | Cria uma sessão            |
| PUT    | /sessoes/{id}          | Atualiza uma sessão        |
| DELETE | /sessoes/{id}          | Remove uma sessão          |

Exemplo de criação de sessão:

```json
{ "dataHora": "2026-12-01T20:00:00", "sala": "Sala 1", "filmeId": 1 }
```
