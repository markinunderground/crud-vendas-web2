package br.edu.vendas.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;
@Entity @Table(name="tb_categoria")
public class Categoria implements Entidade {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=120) @Column(nullable=false,length=120) private String nome;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="categoria_id") private Categoria categoriaPai;
 // Sem cascade REMOVE: a exclusão deve preservar filhos e produtos existentes.
 @OneToMany(mappedBy="categoriaPai") private List<Categoria> subcategorias=new ArrayList<>();
 @Transient private String caminho;
 public Long getId(){return id;}
 public String getNome(){return nome;} public void setNome(String v){nome=v;}
 public Categoria getCategoriaPai(){return categoriaPai;} public void setCategoriaPai(Categoria v){categoriaPai=v;}
 public List<Categoria> getSubcategorias(){return subcategorias;}
 public String getCaminho(){return caminho==null?nome:caminho;} public void setCaminho(String v){caminho=v;}
 @Override public boolean equals(Object o){return this==o || o instanceof Categoria c && id!=null && id.equals(c.getId());}
 @Override public int hashCode(){return Categoria.class.hashCode();}
}
