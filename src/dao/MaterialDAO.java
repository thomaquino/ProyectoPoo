//@author Ramses Zhores Iturrizaga Acosta

package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MaterialDAO {
    
    public List<String> listarMateriales(){
        
        List<String> materiales = new ArrayList<>();
        
        String sql = "SELECT * FROM material";
        
        try (
                Connection con = ConexionBD.conectar();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                materiales.add(rs.getInt("id_material")+" - "+rs.getString("titulo")
                + " - "+rs.getString("autor")+" - "+rs.getString("tipo_material"));
                
            }
        }catch(SQLException e){
            System.out.println("Error al listar materiales: "+e.getMessage());
        }
        return materiales;
    }
    
}
