package br.edu.vendas.converter;
import br.edu.vendas.model.Marca;
import br.edu.vendas.service.MarcaService;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.*;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.application.FacesMessage;
import jakarta.inject.Inject;
@FacesConverter(value="marcaConverter", managed=true)
@Dependent
public class MarcaConverter implements Converter<Marca> {
 @Inject private MarcaService service;
 public Marca getAsObject(FacesContext ctx,UIComponent comp,String value){if(value==null||value.isBlank())return null;try{return service.buscar(Long.valueOf(value));}catch(RuntimeException ex){throw new ConverterException(new FacesMessage(FacesMessage.SEVERITY_ERROR,"Seleção inválida.",null));}}
 public String getAsString(FacesContext ctx,UIComponent comp,Marca value){return value==null||value.getId()==null?"":value.getId().toString();}
}
