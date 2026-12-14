package br.edu.vendas.converter;
import br.edu.vendas.model.Categoria;
import br.edu.vendas.service.CategoriaService;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.convert.*;
import jakarta.inject.Inject;
@FacesConverter(value="categoriaConverter", managed=true)
@Dependent
public class CategoriaConverter implements Converter<Categoria> {
 @Inject private CategoriaService service;
 public Categoria getAsObject(FacesContext ctx,UIComponent comp,String value){if(value==null||value.isBlank())return null;try{return service.buscar(Long.valueOf(value));}catch(RuntimeException ex){throw new ConverterException(new FacesMessage(FacesMessage.SEVERITY_ERROR,"Seleção inválida.",null));}}
 public String getAsString(FacesContext ctx,UIComponent comp,Categoria value){return value==null||value.getId()==null?"":value.getId().toString();}
}
