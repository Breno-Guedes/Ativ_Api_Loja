# Loja de Produtos - API

API REST desenvolvida para o Projeto Integrador da disciplina de Programação para Internet II. O sistema permite cadastrar e gerenciar produtos de uma loja por meio de operações HTTP.

## Integrantes

- Mauro Gutemberg Magalhães Barros
- Breno de Souza Guedes
- Davi de Souza Santos Barbosa

## Informações acadêmicas

- **Curso:** Tecnologia em Análise e Desenvolvimento de Sistemas
- **Instituição:** IFPI - Campus Corrente
- **Disciplina:** Programação para Internet II
- **Professor:** Misael Costa Júnior

## Tecnologias utilizadas

- Java 21
- Spring Boot 3.5.8
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven

## Arquitetura

A aplicação segue uma separação em camadas:

- `controller`: recebe as requisições HTTP e expõe os endpoints.
- `service`: contém as regras de negócio e o tratamento de erros.
- `repository`: realiza a persistência dos dados com Spring Data JPA.
- `model`: representa a entidade `Produto`.

## Modelo de dados

A entidade `Produto` é armazenada na tabela `produtos`.

| Campo | Tipo Java | Descrição |
|---|---|---|
| `id` | `Long` | Identificador gerado automaticamente |
| `nome` | `String` | Nome do produto |
| `descricao` | `String` | Descrição do produto |
| `preco` | `BigDecimal` | Preço do produto |
| `quantidadeEstoque` | `Integer` | Quantidade disponível em estoque |
| `categoria` | `String` | Categoria do produto |
| `marca` | `String` | Marca do produto |
| `codigoBarras` | `String` | Código de barras |

Exemplo de JSON:

```json
{
  "nome": "Camiseta básica",
  "descricao": "Camiseta de algodão para uso diário",
  "preco": 59.90,
  "quantidadeEstoque": 20,
  "categoria": "Vestuário",
  "marca": "IFPI Wear",
  "codigoBarras": "7891234567890"
}
```

## Pré-requisitos

- Java 21
- Maven
- PostgreSQL

## Configuração do banco de dados

1. Crie o banco `projeto_integrador` no PostgreSQL.

```sql
CREATE DATABASE projeto_integrador;
```

2. Na raiz do projeto, copie o arquivo de exemplo de configuração:

```powershell
Copy-Item .env.example .env
```

3. Edite o `.env` e informe o usuário e a senha do PostgreSQL:

```properties
DB_USER=postgres
DB_PASSWORD=sua_senha
```

O arquivo `.env` é carregado automaticamente pelo Spring e está ignorado pelo Git. Também é possível configurar `DB_USER` e `DB_PASSWORD` diretamente como variáveis de ambiente.

As configurações padrão são:

- URL JDBC: `jdbc:postgresql://localhost:5432/projeto_integrador`
- Porta da API: `8081`
- Usuário padrão: `postgres`

Se o banco estiver em outra porta ou usar outro nome, altere `spring.datasource.url` em `src/main/resources/application.properties`.

## Executando o projeto

Na raiz do projeto, compile e execute:

```powershell
mvn clean compile
mvn spring-boot:run
```

Também é possível iniciar a aplicação executando a classe `ApiProjetoApplication` pela IDE.

A API ficará disponível em:

```text
http://localhost:8081
```

## Endpoints

Todos os endpoints de produtos são iniciados por `/produtos`.

| Método | Endpoint | Descrição | Resposta |
|---|---|---|---|
| `POST` | `/produtos` | Cadastra um produto | `201 Created` |
| `GET` | `/produtos` | Lista todos os produtos | `200 OK` |
| `GET` | `/produtos/buscar?nome=camisa` | Busca por parte do nome, sem diferenciar maiúsculas e minúsculas | `200 OK` ou `400 Bad Request` se o nome estiver vazio |
| `GET` | `/produtos/categoria/{categoria}` | Lista produtos pela categoria | `200 OK` |
| `GET` | `/produtos/estoque-baixo?limite=5` | Lista produtos com estoque menor ou igual ao limite; o padrão é `5` | `200 OK` ou `400 Bad Request` se o limite for negativo |
| `GET` | `/produtos/{id}` | Consulta um produto pelo ID | `200 OK` ou `404 Not Found` |
| `PUT` | `/produtos/{id}` | Atualiza os dados de um produto | `200 OK` ou `404 Not Found` |
| `DELETE` | `/produtos/{id}` | Exclui um produto | `204 No Content` ou `404 Not Found` |

### Exemplos

Cadastrar um produto:

```powershell
curl.exe -X POST http://localhost:8081/produtos `
  -H "Content-Type: application/json" `
  -d '{\"nome\":\"Camiseta\",\"descricao\":\"Camiseta de algodao\",\"preco\":59.90,\"quantidadeEstoque\":20,\"categoria\":\"Vestuário\",\"marca\":\"IFPI Wear\",\"codigoBarras\":\"7891234567890\"}'
```

Consultar todos os produtos:

```powershell
curl.exe http://localhost:8081/produtos
```

Buscar por nome:

```powershell
curl.exe "http://localhost:8081/produtos/buscar?nome=camisa"
```

Consultar por ID:

```powershell
curl.exe http://localhost:8081/produtos/1
```

## Testando com Postman

Na raiz do projeto existe a coleção:

```text
Projeto_Integrador.postman_collection.json
```

Para importar no Postman:

1. Selecione **Import**.
2. Carregue o arquivo da coleção.
3. Confirme que a variável `baseUrl` está configurada como `http://localhost:8081`.
4. Execute as requisições individualmente ou use o **Collection Runner**.

A coleção cobre os requisitos funcionais de cadastro, consulta, busca, atualização e exclusão.

## Verificando os dados no PostgreSQL

Com a aplicação em execução, consulte os registros no pgAdmin ou no terminal:

```sql
SELECT * FROM produtos;
```

O Hibernate cria e atualiza a estrutura da tabela automaticamente por causa de:

```properties
spring.jpa.hibernate.ddl-auto=update
```

## Estrutura do projeto

```text
src/
└── main/
    ├── java/br/edu/ifpi/projeto/
    │   ├── ApiProjetoApplication.java
    │   ├── controller/ProdutoController.java
    │   ├── model/Produto.java
    │   ├── repository/ProdutoRepository.java
    │   └── service/ProdutoService.java
    └── resources/application.properties
pom.xml
Projeto_Integrador.postman_collection.json
```
