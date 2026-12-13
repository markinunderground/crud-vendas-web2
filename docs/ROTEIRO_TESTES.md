# Roteiro de validação antes da entrega

Execute depois de configurar o PostgreSQL e publicar o WAR no Tomcat. Os resultados abaixo são **esperados**, não são uma declaração de testes de integração já executados.

| Caso | Procedimento | Resultado esperado |
|---|---|---|
| Inicialização | Acessar a página inicial | Dashboard com Marcas, Categorias, Produtos |
| Marca | Cadastrar, editar, listar, filtrar e excluir uma marca sem produto | Dados persistidos; exclusão pede confirmação |
| Duplicidade | Criar uma marca com nome igual, variando maiúsculas e espaços | Operação rejeitada com mensagem |
| Categoria | Criar raiz, filha e neta | Caminho completo nos menus e na listagem |
| Ciclo | Editar a raiz e selecionar a neta como pai | Operação rejeitada |
| Exclusão de pai | Tentar excluir a raiz com uma filha | Operação rejeitada |
| Produto | Cadastrar nome, preço, estoque, marca e categoria | Produto persistido; associações visíveis |
| Dados inválidos | Nome vazio, preço zero, estoque negativo ou seleção ausente | Cadastro impedido |
| Imagem | Selecionar JPG, PNG e WEBP válidos (um por vez), observar prévia, salvar | Miniatura na tabela; imagem preservada após recarregar |
| Imagem inválida | Selecionar texto renomeado .png ou arquivo acima de 3 MB | Upload rejeitado |
| Edição | Editar preço e trocar imagem; depois editar sem trocar a imagem | Alterações persistidas e imagem mantida quando não substituída |
| Integridade | Excluir marca e categoria ligadas a produto | Operação rejeitada; dados preservados |
| Exclusão | Excluir produto, depois a categoria folha e marca sem vínculos | Registros excluídos |
| Persistência | Reiniciar Tomcat e recarregar | Registros e imagens permanecem disponíveis |
| GitHub | Conferir histórico, scripts SQL, README, screenshots e .gitignore | Repositório pronto para submissão |

## Capturas reais a obter

1. Dashboard.
2. Listagem de marcas com registros de teste.
3. Categorias com pelo menos três níveis.
4. Formulário de produto com prévia de imagem.
5. Listagem de produtos com miniaturas.
6. Exemplo de validação ou confirmação de exclusão.

## Teste local do componente de imagem (sem Maven)

O arquivo `scripts/TesteImagem.java` pode ser compilado com as duas classes Java puras indicadas abaixo, a partir da raiz. Ele testa PNG e JPEG, rejeição de conteúdo falso, limite de bytes e proteção do caminho de arquivos. O teste WEBP requer a dependência ImageIO-WebP e fica para o teste integrado.

```bash
javac -d target/teste-imagem src/main/java/br/edu/vendas/service/RegraException.java src/main/java/br/edu/vendas/service/ImagemService.java scripts/TesteImagem.java
java -cp target/teste-imagem TesteImagem
```
