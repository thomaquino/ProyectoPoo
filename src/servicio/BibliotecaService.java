//@author Jack Thom Cama Aquino

package servicio;

import java.util.Comparator;
import java.util.List;
import modelo.LibroFisico;
import modelo.Prestamo;

public class BibliotecaService {
    
    public long contarLibrosDisponibles(List<LibroFisico> libros){
        
        return libros.stream().filter(LibroFisico::isDisponible).count();
    }
    
    public List<LibroFisico>obtenerLibrosDisponibles(List<LibroFisico> libros){
        
        return libros.stream().filter(LibroFisico::isDisponible).toList();
    }
    
    public List<LibroFisico> ordenarPorTitulo(List<LibroFisico> libros){
        
        return libros.stream().sorted(Comparator.comparing(LibroFisico::getTitulo)).toList();
    }
    
    public long contarPrestamosActivos(List<Prestamo> prestamos){
        
        return prestamos.stream().filter(p -> !p.isDevuelto()).count();
    }
    
}
