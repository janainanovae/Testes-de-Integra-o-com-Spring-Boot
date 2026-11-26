# Consulta de usuário por ID com testes (Spring Boot)

Projeto de estudo com três tipos de teste: exceção, mock (com `verify`) e integração.

## Como executar os testes

Requisitos: Java 17+ e Maven (ou uma IDE que importe projetos Maven).

```
mvn test
```

## Testes

| Classe                            | Tipo               | O que verifica                                                                   |
|-----------------------------------|--------------------|----------------------------------------------------------------------------------|
| `UserServiceTest`                 | Unitário (Mockito) | `UserNotFoundException` quando o usuário não existe                              |
| `UserServiceTest`                 | Unitário (Mockito) | `when().thenReturn()` simula o repositório e `verify()` confere `findById(1L)`   |
| `UserControllerIntegrationTest`   | Integração         | `GET /users/{id}` com H2 em memória: dados retornados (200) e erro (404)         |

## Aplicação

- `GET /users/{id}`: devolve o usuário em JSON, ou 404 com `{"mensagem": "Usuário não encontrado com id: X"}`.
