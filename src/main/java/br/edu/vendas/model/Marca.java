package br.edu.vendas.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="tb_marca")
public class Marca implements Entidade {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=120) @Column(nullable=false, unique=true,length=120) private String nome;
 @Size(max=1000) @Column(length=1000) private String descricao;
 @NotNull @Column(nullable=false) private Boolean ativo=true;
 public Long getId(){return id;}
 public String getNome(){return nome;} public void setNome(String v){nome=v;}
 public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
 public Boolean getAtivo(){return ativo;} public void setAtivo(Boolean v){ativo=v;}
 @Override public boolean equals(Object o){return this==o || o instanceof Marca m && id!=null && id.equals(m.getId());}
 @Override public int hashCode(){return Marca.class.hashCode();}
}
