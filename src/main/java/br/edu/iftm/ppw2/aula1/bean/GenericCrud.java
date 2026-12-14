package br.edu.iftm.ppw2.aula1.bean;
import br.edu.iftm.ppw2.aula1.logic.GenericLogic;
import br.edu.iftm.ppw2.aula1.util.JSFUtil;
import br.edu.vendas.model.Entidade;
import br.edu.vendas.service.RegraException;
import jakarta.faces.context.FacesContext;
import java.util.*;
public abstract class GenericCrud<E extends Entidade,L extends GenericLogic<E>> extends JSFUtil {
 private E entidade; private List<E> entidades=new ArrayList<>(); private EstadoCrud estadoCrud=EstadoCrud.LISTAR; private boolean listaPronta;
 public enum EstadoCrud {CRIAR,ATUALIZAR,LISTAR}
 public void novo(){try{entidade=novaEntiade();estadoCrud=EstadoCrud.CRIAR;}catch(RuntimeException ex){erro(ex);}}
 public void editar(E item){try{entidade=getLogic().buscar(item.getId());estadoCrud=EstadoCrud.ATUALIZAR;}catch(RuntimeException ex){erro(ex);}}
 public void salvar(){try{getLogic().salvar(entidade);addInfo("Salvo com sucesso.");listar();}catch(RuntimeException ex){erro(ex);}}
 public void deletar(E item){try{getLogic().deletar(item);addInfo("Excluído com sucesso.");listar();}catch(RuntimeException ex){erro(ex);}}
 public void listar(){listaPronta=true;estadoCrud=EstadoCrud.LISTAR;entidade=null;try{entidades=getLogic().listar();}catch(RuntimeException ex){erro(ex);}}
 public String abrirPagina(){if(!FacesContext.getCurrentInstance().isPostback())listar();return null;}
 protected void erro(RuntimeException ex){if(ex instanceof RegraException)addErro(ex.getMessage());else{addErro("Não foi possível concluir a operação. Verifique os dados e a conexão.");System.getLogger(getClass().getName()).log(System.Logger.Level.ERROR,"Falha no CRUD",ex);}FacesContext.getCurrentInstance().validationFailed();}
 public E getEntidade(){return entidade;} public List<E> getEntidades(){if(!listaPronta)listar();return entidades;} public EstadoCrud getEstadoCrud(){return estadoCrud;}
 public abstract E novaEntiade(); public abstract L getLogic();
}
