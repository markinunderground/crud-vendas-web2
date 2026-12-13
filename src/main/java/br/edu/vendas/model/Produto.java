package br.edu.vendas.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="tb_produto")
public class Produto implements Entidade {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=120) @Column(nullable=false,length=120) private String nome;
 @Column(columnDefinition="text") private String descricao;
 @NotNull @DecimalMin("0.01") @Digits(integer=10,fraction=2) @Column(nullable=false,precision=12,scale=2) private BigDecimal preco;
 @NotNull @Min(0) @Column(name="quantidade_estoque",nullable=false) private Integer quantidadeEstoque=0;
 @NotNull @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="marca_id",nullable=false) private Marca marca;
 @NotNull @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="categoria_id",nullable=false) private Categoria categoria;
 @Column(name="caminho_imagem",length=100) private String caminhoImagem;
 public Long getId(){return id;}
 public String getNome(){return nome;} public void setNome(String v){nome=v;}
 public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
 public BigDecimal getPreco(){return preco;} public void setPreco(BigDecimal v){preco=v;}
 public Integer getQuantidadeEstoque(){return quantidadeEstoque;} public void setQuantidadeEstoque(Integer v){quantidadeEstoque=v;}
 public Marca getMarca(){return marca;} public void setMarca(Marca v){marca=v;}
 public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria v){categoria=v;}
 public String getCaminhoImagem(){return caminhoImagem;} public void setCaminhoImagem(String v){caminhoImagem=v;}
}
