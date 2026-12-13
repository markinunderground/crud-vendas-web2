package br.edu.vendas.service;
import br.edu.iftm.ppw2.aula1.logic.GenericLogic;
import br.edu.vendas.dao.*;
import br.edu.vendas.model.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import java.util.*;
@ApplicationScoped
public class CategoriaService implements GenericLogic<Categoria> {
 public static String caminho(Categoria c){List<String> nomes=new ArrayList<>();Set<Long> vistos=new HashSet<>();for(Categoria p=c;p!=null;p=p.getCategoriaPai()){if(!vistos.add(p.getId()))throw new RegraException("Hierarquia de categorias inválida.");nomes.add(p.getNome());}Collections.reverse(nomes);return String.join(" / ",nomes);}
 public List<Categoria> listar(){return Jpa.transacao(em->{List<Categoria> itens=Repositorio.listar(em,Categoria.class,"select c from Categoria c left join fetch c.categoriaPai order by c.nome");itens.forEach(c->c.setCaminho(caminho(c)));itens.sort(Comparator.comparing(Categoria::getCaminho,String.CASE_INSENSITIVE_ORDER));return itens;});}
 public Categoria buscar(Long id){return Jpa.transacao(em->{Categoria c=Repositorio.buscar(em,Categoria.class,id);c.setCaminho(caminho(c));return c;});}
 public void salvar(Categoria c){Jpa.transacao(em->{
  // Serializa modificações de hierarquia para evitar ciclos em alterações concorrentes.
  em.createNativeQuery("LOCK TABLE tb_categoria IN SHARE ROW EXCLUSIVE MODE").executeUpdate();
  if(c.getNome()==null||c.getNome().isBlank())throw new RegraException("Informe o nome da categoria.");
  Categoria pai=c.getCategoriaPai()==null?null:Repositorio.buscar(em,Categoria.class,c.getCategoriaPai().getId());
  Set<Long> vistos=new HashSet<>();for(Categoria p=pai;p!=null;p=p.getCategoriaPai())if(!vistos.add(p.getId())||Objects.equals(c.getId(),p.getId()))throw new RegraException("A categoria não pode ser pai de si mesma ou de um ancestral.");
  Categoria alvo=c.getId()==null?new Categoria():Repositorio.buscar(em,Categoria.class,c.getId());alvo.setNome(c.getNome().strip());alvo.setCategoriaPai(pai);if(alvo.getId()==null)em.persist(alvo);return null;});}
 public void deletar(Categoria c){Jpa.transacao(em->{em.createNativeQuery("LOCK TABLE tb_categoria IN SHARE ROW EXCLUSIVE MODE").executeUpdate();Categoria alvo=Repositorio.buscar(em,Categoria.class,c.getId());if(Repositorio.contar(em,"select count(c) from Categoria c where c.categoriaPai.id=:id",c.getId())>0)throw new RegraException("Exclua ou mova as subcategorias antes.");if(Repositorio.contar(em,"select count(p) from Produto p where p.categoria.id=:id",c.getId())>0)throw new RegraException("Categoria vinculada a produtos.");em.remove(alvo);return null;});}
}
