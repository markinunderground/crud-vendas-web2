package br.edu.vendas.dao;
import br.edu.vendas.model.Entidade;
import br.edu.vendas.service.RegraException;
import jakarta.persistence.EntityManager;
import java.util.List;
public class Repositorio {
 public static <T extends Entidade> T buscar(EntityManager em,Class<T> tipo,Long id){
  T item=id==null?null:em.find(tipo,id); if(item==null)throw new RegraException("Registro não encontrado.");return item;
 }
 public static <T> List<T> listar(EntityManager em,Class<T> tipo,String jpql){return em.createQuery(jpql,tipo).getResultList();}
 public static long contar(EntityManager em,String jpql,Long id){return em.createQuery(jpql,Long.class).setParameter("id",id).getSingleResult();}
}
