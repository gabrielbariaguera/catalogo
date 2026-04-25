# Catalogo - Configuracao de Banco de Dados

Este guia explica como configurar o banco para rodar o projeto localmente.

## 1. Requisitos

- Java 17 (JDK)
- Maven Wrapper do projeto
- PostgreSQL 14+ (recomendado)

## 2. Configuracao PostgreSQL (principal)

O projeto usa por padrao o profile `postgres`.

Arquivo de configuracao:
- `src/main/resources/application-postgres.properties`

Valores atuais:
- URL: `jdbc:postgresql://localhost:5432/catalogo_db`
- Usuario: `postgres`
- Senha: `1234`

### 2.1 Criar banco

No PostgreSQL, execute:

```sql
CREATE DATABASE catalogo_db;
```

### 2.2 Ajustar usuario/senha (se necessario)

Se seu usuario/senha forem diferentes, altere no arquivo:

`src/main/resources/application-postgres.properties`

```properties
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

### 2.3 Subir a aplicacao com PostgreSQL

No Windows (PowerShell ou CMD):

```bash
./mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=postgres
```

No Git Bash:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres
```

## 3. Configuracao H2 (opcional)

Para ambiente rapido de teste sem PostgreSQL:

Arquivo:
- `src/main/resources/application-h2.properties`

Subir com profile `h2`:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

Console H2:
- URL: `http://localhost:8080/h2-console`

## 4. Sequencia da tabela de categoria (importante)

A entidade de categoria usa sequencia `tb_categoria_seq`.
Se aparecer erro relacionado a `id` nulo ou sequencia inexistente, execute:

```sql
CREATE SEQUENCE IF NOT EXISTS tb_categoria_seq START 1 INCREMENT 1;

SELECT setval(
  'tb_categoria_seq',
  COALESCE((SELECT MAX(id) FROM tb_categoria), 0) + 1,
  false
);
```

## 5. Usuarios iniciais

Ao iniciar a aplicacao, sao criados/atualizados usuarios padrao:

- Admin
  - Usuario: `admin`
  - Senha: `12345`
  - Perfil: `ADMIN`
- Aluno
  - Usuario: `aluno`
  - Senha: `12345`
  - Perfil: `USER`

## 6. Problemas comuns

### 6.1 Erro de login com admin/aluno

- Reinicie a aplicacao para o inicializador atualizar os usuarios padrao.
- Verifique se o banco conectado e realmente o `catalogo_db`.

### 6.2 Erro de compilacao no IntelliJ por classes nao encontradas

- Configure JDK 17 no projeto e no Maven.
- Reimporte o projeto Maven.
- Limpe cache do IntelliJ (Invalidate Caches) e reconstrua.

---

Se quiser, posso gerar na sequencia um guia rapido de deploy com Docker para PostgreSQL + app.
