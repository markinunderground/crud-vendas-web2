package br.edu.vendas.service;
import br.edu.iftm.ppw2.aula1.logic.GenericLogic;
import br.edu.vendas.dao.*;
import br.edu.vendas.model.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.*;
@ApplicationScoped
public class ProdutoService implements GenericLogic<Produto> {
 private static Produto preparar(Produto p){p.getMarca().getNome();Categoria c=p.getCategoria();c.setCaminho(CategoriaService.caminho(c));return p;}
 public List<Produto> listar(){return Jpa.transacao(em->{List<Produto> itens=Repositorio.listar(em,Produto.class,"select p from Produto p join fetch p.marca join fetch p.categoria order by p.nome");itens.forEach(ProdutoService::preparar);return itens;});}
 public Produto buscar(Long id){return Jpa.transacao(em->preparar(Repositorio.buscar(em,Produto.class,id)));}
 public void salvar(Produto p){salvarComImagem(p,null);}
 public void salvarComImagem(Produto p,byte[] imagem){
  if(p.getNome()==null||p.getNome().isBlank())throw new RegraException("Informe o nome do produto.");
  if(p.getPreco()==null||p.getPreco().signum()<=0)throw new RegraException("O preço deve ser maior que zero.");
  if(p.getQuantidadeEstoque()==null||p.getQuantidadeEstoque()<0)throw new RegraException("O estoque não pode ser negativo.");
  if(p.getMarca()==null||p.getCategoria()==null)throw new RegraException("Selecione marca e categoria.");
  String nova=imagem==null?null:ImagemService.gravar(imagem);
  String anterior;
  try{anterior=Jpa.transacao(em->{Produto alvo=p.getId()==null?new Produto():em.find(Produto.class,p.getId(),LockModeType.PESSIMISTIC_WRITE);if(alvo==null)throw new RegraException("Produto não encontrado.");
   String antiga=alvo.getCaminhoImagem();alvo.setNome(p.getNome().strip());alvo.setDescricao(p.getDescricao());alvo.setPreco(p.getPreco());alvo.setQuantidadeEstoque(p.getQuantidadeEstoque());
   alvo.setMarca(Repositorio.buscar(em,Marca.class,p.getMarca().getId()));alvo.setCategoria(Repositorio.buscar(em,Categoria.class,p.getCategoria().getId()));
   if(nova!=null)alvo.setCaminhoImagem(nova);if(alvo.getId()==null)em.persist(alvo);return antiga;});}
  catch(RuntimeException ex){ImagemService.apagar(nova);throw ex;}
  if(nova!=null)ImagemService.apagar(anterior);
 }
 public void deletar(Produto p){String imagem=Jpa.transacao(em->{Produto alvo=em.find(Produto.class,p.getId(),LockModeType.PESSIMISTIC_WRITE);if(alvo==null)throw new RegraException("Produto não encontrado.");String nome=alvo.getCaminhoImagem();em.remove(alvo);return nome;});ImagemService.apagar(imagem);}
}
