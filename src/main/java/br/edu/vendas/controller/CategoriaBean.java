package br.edu.vendas.controller;
import br.edu.iftm.ppw2.aula1.bean.GenericCrud;
import br.edu.vendas.model.Categoria;
import br.edu.vendas.service.CategoriaService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.*;
import java.util.*;
@Named @SessionScoped
public class CategoriaBean extends GenericCrud<Categoria,CategoriaService> {
 @Inject private CategoriaService service;
 private List<Categoria> opcoes=List.of();
 public Categoria novaEntiade(){opcoes=service.listar();return new Categoria();} public CategoriaService getLogic(){return service;}
 @Override public void editar(Categoria c){super.editar(c);opcoes=service.listar().stream().filter(i->!i.getId().equals(c.getId())).toList();}
 public List<Categoria> getOpcoes(){return opcoes;}
}
