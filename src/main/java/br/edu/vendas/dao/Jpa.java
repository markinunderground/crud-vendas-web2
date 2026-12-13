package br.edu.vendas.dao;
import jakarta.persistence.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import java.util.*;
import java.util.function.Function;
@WebListener
public class Jpa implements ServletContextListener {
 private static EntityManagerFactory fabrica;
 private static String config(String chave,String padrao){String v=System.getenv(chave);return v==null||v.isBlank()?padrao:v;}
 public void contextInitialized(ServletContextEvent e){
  javax.imageio.ImageIO.scanForPlugins();
  Map<String,String> props=new HashMap<>();
  props.put("jakarta.persistence.jdbc.url",config("DB_URL","jdbc:postgresql://localhost:5432/crud_vendas"));
  props.put("jakarta.persistence.jdbc.user",config("DB_USER","postgres"));
  props.put("jakarta.persistence.jdbc.password",config("DB_PASSWORD",""));
  fabrica=Persistence.createEntityManagerFactory("my_persistence_unit",props);
 }
 public void contextDestroyed(ServletContextEvent e){if(fabrica!=null&&fabrica.isOpen())fabrica.close();}
 public static <T> T transacao(Function<EntityManager,T> operacao){
  EntityManager em=fabrica.createEntityManager(); EntityTransaction tx=em.getTransaction();
  try {tx.begin();T resultado=operacao.apply(em);tx.commit();return resultado;}
  catch(RuntimeException ex){if(tx.isActive())tx.rollback();throw ex;}
  finally {em.close();}
 }
}
