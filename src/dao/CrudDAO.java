//@author Jack Thom Cama Aquino

package dao;

import java.util.List;

public interface CrudDAO <T> {
    
    boolean registrar(T objeto);
    
    T buscar(int id);
    
    List <T> listar();
    
    boolean actualizar(T objeto);
    
    boolean eliminar(int id);
    
}
