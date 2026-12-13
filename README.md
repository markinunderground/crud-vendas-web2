# Sistema de Vendas — CRUD WEB 2

Atividade prática de Programação WEB 2 — IFTM, professor Danilo Souza Almeida.

**Integrantes:** preencher com os nomes reais antes da entrega.

## Objetivo

Módulo de catálogo com cadastro, consulta, edição e exclusão de marcas, categorias hierárquicas e produtos com imagem. A aplicação mantém o template, o componente de toolbar, o `GenericCrud`, o `GenericLogic` e o `JSFUtil` do projeto-base `ppw2-java-web-maven`, adaptados quando necessário. O cadastro de usuários da aula original foi retirado do módulo de vendas; o arquivo-base original permanece separado.

## Tecnologias

Java 17+, Maven 3.9+, Jakarta Faces 4.0, PrimeFaces 15, Weld CDI 5, Hibernate ORM 6.6/JPA, Hibernate Validator e PostgreSQL. Foi selecionado **Apache Tomcat 10.1** (Servlet 6.0 / Jakarta EE 10) para a execução, com JPA resource-local. O projeto-base possuía dependências Jakarta EE 11 preliminares; elas foram alinhadas ao ambiente Tomcat 10.1. Não é um projeto para Tomcat 9 (javax).

## Executar no Windows

1. Instale o JDK 17 (ou 21), Maven, PostgreSQL e Tomcat 10.1. Confira `java -version` e `mvn -version`.
2. No pgAdmin, crie um banco de dados chamado `crud_vendas`. Abra o Query Tool **nesse banco**, execute `sql/01_ddl.sql` e, opcionalmente, `sql/02_dml.sql` uma única vez para inserir dados de teste. Não execute o DML repetidamente no mesmo banco.
3. Abra o terminal PowerShell na pasta que contém o `pom.xml` e execute:

   ```powershell
   mvn clean package
   ```

4. Copie `target/ppw2-java-web-maven.war` para a pasta `webapps` do Tomcat. Configure as variáveis abaixo **no mesmo terminal que iniciará o Tomcat**, substituindo a senha pelo valor real do seu PostgreSQL. Não envie sua senha ao GitHub.

   ```powershell
   $env:DB_URL = 'jdbc:postgresql://localhost:5432/crud_vendas'
   $env:DB_USER = 'postgres'
   $env:DB_PASSWORD = 'SUA_SENHA_REAL'
   $env:UPLOAD_DIR = "$env:USERPROFILE\crud-vendas-imagens"
   # Ajuste para a pasta real em que extraiu o Tomcat:
   & 'C:\apache-tomcat-10.1\bin\catalina.bat' run
   ```

5. Acesse `http://localhost:8080/ppw2-java-web-maven/`. Cadastre marcas e categorias antes de cadastrar produtos. Para parar, use Ctrl+C no terminal do servidor.

Também é possível abrir a pasta do projeto no NetBeans como Maven Web Application, registrar um servidor Tomcat 10.1 e executar. Nesse caso, o processo do servidor deve herdar as variáveis de ambiente acima (reinicie a IDE após configurá-las no sistema).

### Configuração

| Variável | Padrão |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/crud_vendas` |
| `DB_USER` | `postgres` |
| `DB_PASSWORD` | vazio (informe a senha real) |
| `UPLOAD_DIR` | `crud-vendas-imagens` na pasta pessoal do usuário do servidor |

O Hibernate valida o esquema na inicialização; o DDL precisa ser executado previamente. Se a inicialização falhar, confira as mensagens no terminal do Tomcat, o serviço PostgreSQL, as credenciais e o banco. Em Linux/macOS use `export` para as variáveis e `bin/catalina.sh run` para iniciar o servidor.

## Funcionalidades e regras

- **Marca:** nome obrigatório e único, inclusive sem diferenciar maiúsculas de minúsculas; descrição, status ativo, edição e exclusão. A exclusão de marca ligada a produto é impedida; é possível desativá-la.
- **Categoria:** raiz sem pai e subcategorias em múltiplos níveis. Os menus mostram o caminho completo, como Informática / Periféricos / Teclados. O serviço rejeita ciclos e exclusão de categoria com filhos ou produtos. Não usamos exclusão em cascata para preservar os vínculos.
- **Produto:** nome, descrição, preço positivo, estoque não negativo, marca e categoria obrigatórias; CRUD com upload JPG/JPEG, PNG e WEBP. O limite de entrada é 3 MB; o arquivo é validado e convertido para PNG, armazenado fora do WAR com nome UUID. O caminho é salvo no PostgreSQL. A substituição ou exclusão remove a imagem antiga após a transação bem-sucedida. A imagem é opcional.
- **Interface:** tabelas PrimeFaces, filtros, ordenação, paginação, prévia/miniatura da imagem, mensagens growl e confirmação de exclusão.

## Arquitetura

```
src/main/java/br/edu/vendas/
  model/       Entidades JPA e Bean Validation
  dao/         EntityManager e consultas genéricas
  service/     Regras de negócio e transações
  controller/  Beans CDI de sessão e servlet de imagens
  converter/   Conversores Faces de Marca e Categoria
src/main/java/br/edu/iftm/ppw2/aula1/
  bean/        GenericCrud reaproveitado
  logic/       GenericLogic reaproveitado
  util/        JSFUtil e exceção original
src/main/webapp/  Páginas XHTML, template e recursos visuais do projeto-base
sql/             DDL e dados de teste
```

O sistema é um exercício local de catálogo, sem autenticação ou controle de acesso. Não o exponha à internet sem implementar essas proteções. Por usar beans de sessão conforme o enunciado, mantenha uma edição por módulo de cada vez, evitando editar o mesmo cadastro em várias abas simultaneamente.

## Validação e capturas de tela

Consulte `docs/ROTEIRO_TESTES.md`. O código passou por revisão estrutural e testes locais do componente de imagem com Java puro, mas o servidor, PostgreSQL, dependências Maven e a interface ainda precisam ser validados no ambiente de execução real. Após executar, salve capturas reais em `docs/capturas/` e inclua os links no README, conforme a exigência do professor. Não foram geradas capturas simuladas.

## GitHub

O ZIP contém um repositório Git local com commits de implementação separados por etapas. Para conferir o histórico, execute `git log --oneline`. Crie um repositório vazio no GitHub (sem README inicial), ajuste a identificação dos integrantes, acrescente capturas reais, faça um novo commit e publique:

```bash
git status
git add README.md docs/
git commit -m "docs: registrar integrantes e evidências de execução"
git remote add origin https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git
git push -u origin main
```

Submeta o link do repositório no AVA. Não publique credenciais, a pasta `target` nem arquivos locais de uploads.
