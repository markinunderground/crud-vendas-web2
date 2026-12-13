package br.edu.vendas.service;
import br.edu.iftm.ppw2.aula1.logic.GenericLogic;
import br.edu.vendas.dao.*;
import br.edu.vendas.model.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.*;
import java.util.*;
@ApplicationScoped
public class MarcaService implements GenericLogic<Marca> {
 public List<Marca> listar(){return Jpa.transacao(em->Repositorio.listar(em,Marca.class,"select m from Marca m order by m.nome"));}
 public Marca buscar(Long id){return Jpa.transacao(em->Repositorio.buscar(em,Marca.class,id));}
 public void salvar(Marca m){Jpa.transacao(em->{
  if(m.getNome()==null||m.getNome().isBlank())throw new RegraException("Informe o nome da marca.");m.setNome(m.getNome().strip());
  String q="select count(m) from Marca m where lower(m.nome)=lower(:nome)"+(m.getId()!=null?" and m.id<>:id":"");
  TypedQuery<Long> consulta=em.createQuery(q,Long.class).setParameter("nome",m.getNome());if(m.getId()!=null)consulta.setParameter("id",m.getId());
  if(consulta.getSingleResult()>0)throw new RegraException("Já existe uma marca com esse nome.");
  Marca alvo=m.getId()==null?new Marca():Repositorio.buscar(em,Marca.class,m.getId());alvo.setNome(m.getNome());alvo.setDescricao(m.getDescricao());alvo.setAtivo(m.getAtivo());if(alvo.getId()==null)em.persist(alvo);return null;});}
 public void deletar(Marca m){Jpa.transacao(em->{Marca alvo=Repositorio.buscar(em,Marca.class,m.getId());if(Repositorio.contar(em,"select count(p) from Produto p where p.marca.id=:id",m.getId())>0)throw new RegraException("Marca vinculada a produtos. Desative-a na edição.");em.remove(alvo);return null;});}
}
