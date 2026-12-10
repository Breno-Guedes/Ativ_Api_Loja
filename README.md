# Alunos
- Mauro Gutemberg Magalhães Barros
- Breno de Souza Guedes
- Davi de Souza Santos Barbosa

# Loja de Produtos — Projeto integrador

Backend para cadastro e gerenciamento do catálogo de uma loja, desenvolvido com Spring Boot, Spring Data JPA e PostgreSQL.

**Curso:** Tecnologia em Análise e Desenvolvimento de Sistemas — IFPI Campus Corrente  
**Disciplina:** Programação para Internet II  
**Professor:** Misael Costa Júnior

## Entidade e banco de dados

A entidade `Produto` representa um produto à venda e possui:

| Atributo | Tipo Java |
|---|---|
| `id` | `Long` |
| `nome` | `String` |
| `descricao` | `String` |
| `preco` | `BigDecimal` |
| `quantidadeEstoque` | `Integer` |

O recurso da API é `/produtos`, armazenado na tabela `produtos`.

Crie o banco `projeto_integrador` no PostgreSQL. As configurações ficam em `src/main/resources/application.properties`. Por padrão, o usuário é `postgres`; informe a senha pela variável de ambiente `DB_PASSWORD` e, se necessário, altere `DB_USER`, a porta ou a URL JDBC. Não publique credenciais reais.

## Execução

Requisitos: Java 21 ou superior, Maven e PostgreSQL.

Na raiz do projeto:

```bash
mvn clean compile
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8081`.

## Endpoints

| Método | Endpoint | Resultado |
|---|---|---|
| `POST` | `/produtos` | Cadastra produto (201) |
| `GET` | `/produtos` | Lista produtos |
| `GET` | `/produtos/{id}` | Consulta por ID (404 se não existir) |
| `PUT` | `/produtos/{id}` | Atualiza produto (404 se não existir) |
| `DELETE` | `/produtos/{id}` | Exclui produto (204; 404 se não existir) |

Exemplo de corpo JSON para cadastro e atualização:

```json
{
  "nome": "Camiseta",
  "descricao": "Camiseta de algodão",
  "preco": 59.90,
  "quantidadeEstoque": 20
}
```

Para verificar os registros no pgAdmin:

```sql
SELECT * FROM produtos;
```

A coleção `Projeto_Integrador.postman_collection.json` contém exemplos de requisições para todos os endpoints.
