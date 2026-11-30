/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.util.List;

/**
 *
 * @author jtcaq
 */
public interface CrudDAO <T> {
    
    boolean registrar(T objeto);
    
    T buscar(int id);
    
    List <T> listar();
    
    boolean actualizar(T objeto);
    
    boolean eliminar(int id);
    
}
