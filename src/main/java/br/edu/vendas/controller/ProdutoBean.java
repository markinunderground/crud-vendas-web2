package br.edu.vendas.controller;
import br.edu.iftm.ppw2.aula1.bean.GenericCrud;
import br.edu.vendas.model.*;
import br.edu.vendas.service.*;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.*;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.*;
import java.io.*;
import java.util.*;
@Named @SessionScoped
public class ProdutoBean extends GenericCrud<Produto,ProdutoService> {
 @Inject private ProdutoService service;
 @Inject private MarcaService marcaService;
 @Inject private CategoriaService categoriaService;
 private List<Marca> marcas=List.of();private List<Categoria> categorias=List.of();private byte[] imagem;
 private void carregarOpcoes(){marcas=marcaService.listar();categorias=categoriaService.listar();}
 public Produto novaEntiade(){imagem=null;carregarOpcoes();return new Produto();} public ProdutoService getLogic(){return service;}
 @Override public void editar(Produto p){imagem=null;super.editar(p);carregarOpcoes();}
 @Override public void listar(){imagem=null;super.listar();}
 @Override public void salvar(){try{service.salvarComImagem(getEntidade(),imagem);addInfo("Produto salvo com sucesso.");listar();}catch(RuntimeException ex){erro(ex);}}
 public void receberImagem(FileUploadEvent evento){try(InputStream in=evento.getFile().getInputStream()){imagem=ImagemService.validar(in,evento.getFile().getFileName());addInfo("Imagem selecionada. Clique em Salvar para gravá-la.");}catch(RegraException ex){addErro(ex.getMessage());}catch(IOException ex){addErro("Não foi possível ler a imagem.");}}
 public boolean isImagemNova(){return imagem!=null;}
 public StreamedContent getPreview(){if(imagem==null)return null;byte[] dados=imagem;return DefaultStreamedContent.builder().contentType("image/png").stream(()->new ByteArrayInputStream(dados)).build();}
 public List<Marca> getMarcas(){return marcas;}public List<Categoria> getCategorias(){return categorias;}
}
