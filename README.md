# Baozi Store API

API REST desenvolvida em Java com Spring Boot para o estudo de caso da Baozi Store. O projeto permite cadastrar e consultar clientes, produtos e pedidos, além de excluir registros, conforme os requisitos da atividade prática de Desenvolvimento Web Back-End.

## Tecnologias

- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA / Hibernate
- MySQL 8.4
- Maven
- Postman

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/baozistore/
│   │   ├── BaoziStoreApiApplication.java
│   │   ├── controller/
│   │   │   ├── ClienteController.java
│   │   │   ├── ProdutoController.java
│   │   │   └── PedidoController.java
│   │   ├── model/
│   │   │   ├── Cliente.java
│   │   │   ├── Produto.java
│   │   │   └── Pedido.java
│   │   └── repository/
│   │       ├── ClienteRepository.java
│   │       ├── ProdutoRepository.java
│   │       └── PedidoRepository.java
│   └── resources/application.properties
└── test/
    ├── java/com/baozistore/BaoziStoreApiApplicationTests.java
    └── resources/application-test.properties

postman/Baozi_Store.postman_collection.json
docker-compose.yml
pom.xml
```

## 1. Pré-requisitos

Instale:

- JDK 17 ou superior;
- Maven 3.9 ou superior;
- Docker Desktop (recomendado para iniciar o MySQL);
- Postman (para executar os testes da atividade).

## 2. Iniciar o banco MySQL

No terminal, dentro da pasta do projeto, execute:

```bash
docker compose up -d
```

O Docker iniciará o MySQL e criará o banco `baozi_store` com estas configurações locais de desenvolvimento:

| Configuração | Valor |
|---|---|
| Host | localhost |
| Porta | 3306 |
| Banco | baozi_store |
| Usuário | baozi |
| Senha | baozi123 |

As credenciais são apenas para desenvolvimento local. Não reutilize essas senhas em um ambiente de produção.

## 3. Executar a API

Na raiz do projeto, rode:

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

O Spring Data JPA/Hibernate criará as tabelas automaticamente na primeira execução. Para interromper a aplicação, use `Ctrl + C`.

> Caso já tenha um MySQL instalado na máquina, ajuste `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` no ambiente ou altere os valores de `src/main/resources/application.properties`.

## 4. Executar os testes automatizados

Com Maven instalado, execute:

```bash
mvn test
```

Os testes usam um banco H2 em memória, separado do MySQL, e verificam o fluxo de cadastro, consulta e exclusão.

## 5. Testar pelo Postman

1. Abra o Postman.
2. Clique em **Import**.
3. Selecione `postman/Baozi_Store.postman_collection.json`.
4. Inicie a API e execute as requisições na ordem apresentada na coleção.
5. Antes de enviar o POST de cliente, troque `RhyanGabrielSEURU` pelo seu nome seguido do RU, conforme solicitado no enunciado.
6. Faça capturas de tela das respostas para inserir no relatório da atividade.

A coleção salva automaticamente os IDs retornados pelos POSTs e os reutiliza nos GETs por ID e DELETEs.

### Dados de exemplo usados na coleção

**Cliente** (substitua o nome pelo nome + RU real):

```json
{
  "nome": "RhyanGabrielSEURU",
  "clienteDesde": "2026-11-30"
}
```

**Produto:**

```json
{
  "nome": "Baozi Tradicional de Carne",
  "preco": 8.50,
  "estoque": true
}
```

**Pedido:**

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 5
}
```

Na coleção do Postman, os IDs são preenchidos automaticamente; não é necessário assumir que serão sempre `1`.

## 6. Endpoints disponíveis

| Método | Rota | Descrição |
|---|---|---|
| POST | `/clientes` | Cadastrar cliente |
| GET | `/clientes` | Listar clientes |
| GET | `/clientes/{id}` | Consultar cliente por ID |
| DELETE | `/clientes/{id}` | Excluir cliente |
| POST | `/produtos` | Cadastrar produto |
| GET | `/produtos` | Listar produtos |
| GET | `/produtos/{id}` | Consultar produto por ID |
| DELETE | `/produtos/{id}` | Excluir produto |
| POST | `/pedidos` | Registrar pedido |
| GET | `/pedidos` | Listar pedidos |
| GET | `/pedidos/{id}` | Consultar pedido por ID |
| DELETE | `/pedidos/{id}` | Excluir pedido |

Todos os endpoints recebem ou retornam JSON quando aplicável.

## Regras implementadas

- O ID é gerado automaticamente pelo banco de dados.
- Cliente exige nome e data de cadastro.
- Produto exige nome, preço maior que zero e informação de estoque.
- Pedido exige cliente existente, produto existente e quantidade maior ou igual a 1.
- Um cliente ou produto vinculado a um pedido não pode ser excluído antes da exclusão do pedido. Nessa situação, a API responde com HTTP 409 (Conflict).
- Consultas de IDs inexistentes retornam HTTP 404 (Not Found).

## 7. Publicar no GitHub

Crie um repositório vazio no GitHub, por exemplo `baozi-store-api`. Depois, abra o terminal na pasta do projeto e execute (substituindo a URL pela URL do seu repositório):

```bash
git init
git add .
git commit -m "Adiciona API REST da Baozi Store"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/baozi-store-api.git
git push -u origin main
```

Não inclua senhas pessoais ou dados privados no repositório. O arquivo `.gitignore` já exclui pastas de compilação e arquivos `.env`.
