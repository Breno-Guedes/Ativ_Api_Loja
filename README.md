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
| `categoria` | `String` |
| `marca` | `String` |
| `codigoBarras` | `String` |

O recurso da API é `/produtos`, armazenado na tabela `produtos`.

Crie o banco `projeto_integrador` no PostgreSQL. Copie `.env.example` para `.env` e informe as credenciais locais do PostgreSQL nesse arquivo. O `application.properties` carrega `.env` se existir; alternativamente, as variáveis de ambiente `DB_USER` e `DB_PASSWORD` podem ser usadas. Ajuste a URL JDBC se a porta ou o banco forem diferentes. O arquivo `.env` está ignorado pelo Git; não publique credenciais reais.

No PowerShell, crie o arquivo local com:

```powershell
Copy-Item .env.example .env
```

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
| `GET` | `/produtos/buscar?nome=camisa` | Busca produtos por parte do nome (ignora maiúsculas/minúsculas) |
| `GET` | `/produtos/categoria/{categoria}` | Filtra produtos por categoria |
| `GET` | `/produtos/estoque-baixo?limite=5` | Lista produtos com estoque menor ou igual ao limite (padrão: 5) |
| `GET` | `/produtos/{id}` | Consulta por ID (404 se não existir) |
| `PUT` | `/produtos/{id}` | Atualiza produto (404 se não existir) |
| `DELETE` | `/produtos/{id}` | Exclui produto (204; 404 se não existir) |

Exemplo de corpo JSON para cadastro e atualização:

```json
{
  "nome": "Camiseta",
  "descricao": "Camiseta de algodão",
  "preco": 59.90,
  "quantidadeEstoque": 20,
  "categoria": "Vestuário",
  "marca": "IFPI Wear",
  "codigoBarras": "7891234567890"
}
```

Para verificar os registros no pgAdmin:

```sql
SELECT * FROM produtos;
```

A coleção `Projeto_Integrador.postman_collection.json` contém exemplos de requisições para todos os endpoints.
