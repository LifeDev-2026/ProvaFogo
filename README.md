# Stud-SIS

Documentação do fluxo de trabalho com Git e GitLab do projeto. Para detalhes do backend (tecnologias, estrutura, como rodar), veja [backend/README.md](backend/README.md).

## Estrutura de branches (Git Flow)

- **`main`** — branch de produção. Protegida. Só recebe merge de `develop` em releases.
- **`develop`** — branch de integração. Protegida. É pra onde toda `feature/*` é mesclada. É a **default branch** do projeto no GitLab.
- **`feature#<n>-descricao-curta`** — branch de trabalho, uma por tarefa/issue. Criada a partir da `develop`.

```
main  ←── develop ←── feature#N-descricao
```

## Fluxo de uma tarefa

1. Atualize sua `develop` local antes de começar:
   ```
   git checkout develop
   git pull
   ```
2. Crie a branch de feature a partir dela:
   ```
   git checkout -b feature#N-descricao-curta
   ```
3. Trabalhe e commite (veja convenção abaixo).
4. **Antes de abrir a MR**, sincronize com a `develop` de novo — outras pessoas podem ter mesclado algo nesse meio tempo:
   ```
   git checkout develop
   git pull
   git checkout feature#N-descricao-curta
   git merge develop
   ```
   Resolva conflitos aqui, na sua branch, não na MR.
5. Push da branch e abra a Merge Request no GitLab, com destino `develop` (já é o padrão).
6. Peça revisão. Só mescla depois de aprovado.
7. Ao mesclar, marque **Delete source branch** (evita acúmulo de branches mortas).

## Commits

Seguimos [Conventional Commits](https://www.conventionalcommits.org/):

```
<tipo>: <descrição curta no imperativo>
```

Tipos mais usados: `feat`, `fix`, `chore`, `docs`, `refactor`, `test`.

Exemplos:
```
feat: adiciona campo natureza ao Produto
fix: corrige mapeamento de data no ProdutoService
chore: adiciona .gitignore na raiz
```

## `.gitignore`

Configuração de IDE (`.idea/`, `.vscode/`) e build (`target/`) não são versionadas — cada dev usa a IDE que quiser (VSCode, IntelliJ) sem gerar conflito de arquivo de configuração. Segredos (`.env`) também são ignorados; nunca commitar credenciais reais.

## Variáveis de ambiente

A aplicação lê configuração via variáveis de ambiente, com defaults sensatos pra rodar local sem setar nada. Veja `backend/src/main/resources/application.yaml`.

| Variável | Padrão (local) |
|---|---|
| `DB_HOST` | `localhost` |
| `DB_PORT` | `5432` |
| `DB_NAME` | `demo` |
| `DB_USERNAME` | `postgres` |
| `DB_PASSWORD` | `postgres` |
| `SERVER_PORT` | `8081` |
