# Stud-SIS

Backend do sistema Stud-SIS, construído com Spring Boot (Java 21+). O frontend em Angular será integrado futuramente; por ora, apenas a API Java é executada.

## Tecnologias

- Java 21
- Spring Boot 4 (Web, Data JPA, Validation)
- PostgreSQL
- Lombok

## Estrutura do projeto

```
stud-sis/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/studsis/stud_sis/
│   │   │   ├── StudSisApplication.java     # classe principal
│   │   │   │
│   │   │   ├── controller/                 # endpoints REST
│   │   │   │   ├── HealthController.java
│   │   │   │   ├── ProdutoController.java
│   │   │   │   └── GrupoController.java
│   │   │   │
│   │   │   ├── service/                    # regras de negócio
│   │   │   │   ├── ProdutoService.java
│   │   │   │   └── GrupoService.java
│   │   │   │
│   │   │   ├── repository/                 # acesso a dados (Spring Data JPA)
│   │   │   │   ├── ProdutoRepository.java
│   │   │   │   └── GrupoRepository.java
│   │   │   │
│   │   │   ├── model/                      # entidades JPA
│   │   │   │   ├── Produto.java
│   │   │   │   └── Grupo.java
│   │   │   │
│   │   │   ├── dto/                        # objetos de entrada/saída da API
│   │   │   │   ├── ProdutoRequestDTO.java
│   │   │   │   ├── ProdutoResponseDTO.java
│   │   │   │   ├── GrupoRequestDTO.java
│   │   │   │   └── GrupoResponseDTO.java
│   │   │   │
│   │   │   ├── config/                     # configurações (vazio por enquanto)
│   │   │   │
│   │   │   └── exception/                  # tratamento de erros
│   │   │       ├── ResourceNotFoundException.java
│   │   │       └── GlobalExceptionHandler.java
│   │   │
│   │   └── resources/
│   │       └── application.yaml            # configuração (porta, banco, etc.)
│   │
│   └── test/
│       └── java/com/studsis/stud_sis/
│           └── StudSisApplicationTests.java
```

## Convenções

- Tabelas do domínio da empresa ficam no schema `sch_empresa` (Postgres), declarado explicitamente em cada entidade via `@Table(schema = "sch_empresa")`.
- Colunas de entidades JPA sempre com `@Column(name = "...")` explícito, sem depender da estratégia padrão de nomenclatura do Hibernate.

## Como rodar

1. Suba um PostgreSQL local acessível conforme configurado em `src/main/resources/application.yaml` (porta, usuário, senha, database).
2. Como `spring.jpa.hibernate.ddl-auto` está como `none`, crie o schema e as tabelas manualmente. Todas as tabelas do domínio da empresa ficam no schema `sch_empresa`:

   ```sql
   CREATE SCHEMA IF NOT EXISTS sch_empresa;

   CREATE TABLE sch_empresa.grupo (
       id BIGSERIAL PRIMARY KEY,
       nome VARCHAR(255) NOT NULL,
       ativo BOOLEAN NOT NULL DEFAULT TRUE
   );

   CREATE TABLE sch_empresa.produto (
       id BIGSERIAL PRIMARY KEY,
       nome VARCHAR(255) NOT NULL,
       descricao VARCHAR(500),
       preco NUMERIC(10,2) NOT NULL,
       quantidade_estoque INTEGER NOT NULL,
       ativo BOOLEAN NOT NULL DEFAULT TRUE,
       grupo_id BIGINT REFERENCES sch_empresa.grupo(id)
   );
   ```

3. Rode a aplicação pela IDE ou via Maven:

   ```bash
   ./mvnw spring-boot:run
   ```

4. A API sobe em `http://localhost:8081` (porta definida em `application.yaml`).

## Endpoints disponíveis

### Health check

| Método | Rota | Descrição |
|---|---|---|
| GET | `/` | Confirma que a API está no ar |
| GET | `/api/health` | Retorna `ok` |

### Produto

| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/produtos` | Lista todos os produtos |
| GET | `/api/produtos/{id}` | Busca um produto por id |
| POST | `/api/produtos` | Cria um produto |
| PUT | `/api/produtos/{id}` | Atualiza um produto |
| DELETE | `/api/produtos/{id}` | Remove um produto |

**Corpo de requisição (POST/PUT):** `grupoId` é opcional.

```json
{
  "nome": "Notebook",
  "descricao": "Notebook 15 polegadas",
  "preco": 3500.00,
  "quantidadeEstoque": 10,
  "ativo": true,
  "grupoId": 1
}
```

### Grupo

| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/grupos` | Lista todos os grupos |
| GET | `/api/grupos/{id}` | Busca um grupo por id |
| POST | `/api/grupos` | Cria um grupo |
| PUT | `/api/grupos/{id}` | Atualiza um grupo |
| DELETE | `/api/grupos/{id}` | Remove um grupo |

**Corpo de requisição (POST/PUT):**

```json
{
  "nome": "Eletrônicos",
  "ativo": true
}
```

## Roadmap

- [ ] Subgrupo
- [ ] Unidade de medida
- [ ] Definir demais módulos/domínios do sistema
- [ ] Integrar frontend em Angular
