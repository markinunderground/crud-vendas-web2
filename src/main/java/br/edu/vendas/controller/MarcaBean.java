package br.edu.vendas.controller;
import br.edu.iftm.ppw2.aula1.bean.GenericCrud;
import br.edu.vendas.model.Marca;
import br.edu.vendas.service.MarcaService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.*;
@Named @SessionScoped
public class MarcaBean extends GenericCrud<Marca,MarcaService> {
 @Inject private MarcaService service;
 public Marca novaEntiade(){return new Marca();} public MarcaService getLogic(){return service;}
}
