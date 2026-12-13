package br.edu.iftm.ppw2.aula1.logic;
import java.io.Serializable;
import java.util.List;
public interface GenericLogic<E> extends Serializable {
 void salvar(E entidade); void deletar(E entidade); List<E> listar(); E buscar(Long id);
}
