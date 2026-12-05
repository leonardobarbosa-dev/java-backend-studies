# JDBC

Módulo focado no acesso a bancos de dados relacionais utilizando JDBC (Java Database Connectivity), API que permite estabelecer conexões, executar comandos SQL e manipular resultados diretamente pelo Java.

Os exemplos abordam o gerenciamento de conexões, execução de comandos SQL, consultas, manipulação de resultados, RowSets, controle de transações e implementação de operações CRUD.

---

## Tópicos Estudados

### 1. Connection

Estudo do estabelecimento e gerenciamento de conexões com o banco de dados utilizando JDBC e `DriverManager`, além do gerenciamento de recursos com try-with-resources.

- ConnectionFactory
- ConnectionFactoryTest

---

### 2. Statements

Estudo das diferentes formas de execução de comandos SQL utilizando `Statement`, `PreparedStatement` e `CallableStatement`, incluindo consultas, atualizações e chamadas de Stored Procedures.

- PublisherRepository
- PublisherRepositoryTest

---

### 3. ResultSet

Estudo da leitura e manipulação dos resultados retornados pelas consultas SQL, além da obtenção de metadados sobre os resultados e o banco de dados.

- Publisher
- PublisherRepository

---

### 4. RowSet

Estudo das implementações de RowSet, incluindo manipulação de resultados conectados e desconectados do banco de dados, além do acompanhamento de eventos por meio de listeners.

- PublisherRepositoryRowSet
- PublisherServiceRowSet
- CustomRowSetListener
- PublisherRepositoryRowSetTest

---

### 5. Transactions

Estudo do controle de transações utilizando JDBC, permitindo confirmar ou desfazer operações realizadas no banco de dados por meio de commit e rollback.

- PublisherRepository

---

### 6. CRUD (Create, Read, Update, Delete)

Implementação de operações CRUD utilizando JDBC e PreparedStatement, aplicando uma organização em camadas para separar as responsabilidades de acesso aos dados e regras de negócio.

O exemplo utiliza as entidades Publisher e Anime, incluindo o relacionamento entre elas por meio de chave estrangeira.

- ConnectionFactory
- Publisher
- Anime
- PublisherRepository
- AnimeRepository
- PublisherService
- AnimeService
- CrudTest

---

## Objetivo do Módulo

Compreender o funcionamento do JDBC e desenvolver a capacidade de integrar aplicações Java com bancos de dados relacionais.

Os exemplos permitem praticar o gerenciamento de conexões, execução de comandos SQL, manipulação de resultados e controle de transações, consolidando esses conhecimentos por meio de uma implementação CRUD.