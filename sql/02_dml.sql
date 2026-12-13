-- Dados fictícios de demonstração. Execute depois do DDL, em banco vazio.
BEGIN;
INSERT INTO tb_marca(nome,descricao,ativo) VALUES ('Marca Exemplo','Marca fictícia para teste',TRUE), ('Outra Marca','Segunda marca de teste',TRUE);
DO $$
DECLARE raiz BIGINT; filha BIGINT; neta BIGINT; marca BIGINT;
BEGIN
 INSERT INTO tb_categoria(nome) VALUES ('Informática') RETURNING id INTO raiz;
 INSERT INTO tb_categoria(nome,categoria_id) VALUES ('Periféricos',raiz) RETURNING id INTO filha;
 INSERT INTO tb_categoria(nome,categoria_id) VALUES ('Teclados',filha) RETURNING id INTO neta;
 SELECT id INTO marca FROM tb_marca WHERE nome='Marca Exemplo';
 INSERT INTO tb_produto(nome,descricao,preco,quantidade_estoque,marca_id,categoria_id) VALUES ('Teclado de exemplo','Produto fictício',129.90,15,marca,neta);
END $$;
COMMIT;
