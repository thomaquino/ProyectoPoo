//@author Flor Karina Garcia Rojas

package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import modelo.Prestamo;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.LibroFisico;
import modelo.Usuario;

public class PrestamoDAO implements CrudDAO<Prestamo>{
    
    public int obtenerStock(int idLibro){
    
    String sql ="SELECT stock FROM libro_fisico WHERE material_id_material = ?";
    
    try(Connection con = ConexionBD.conectar();
        PreparedStatement ps =con.prepareStatement(sql)){

        ps.setInt(1, idLibro);
        ResultSet rs =ps.executeQuery();

        if(rs.next()){

            return rs.getInt("stock");

        }

    }catch(SQLException e){

        System.out.println(e.getMessage()
        );

    }

    return 0;
    }
    
    @Override
    public boolean registrar(Prestamo prestamo) {

    int stock = new LibroFisicoDAO().obtenerStock(prestamo.getLibro().getId());

    if(stock <= 0){
            throw new IllegalStateException(
                "No hay ejemplares disponibles");
        }
    
    String sqlPrestamo = "INSERT INTO prestamo (fecha_prestamo, fecha_devolucion, "
                    + "devuelto,usuario_id_usuario, libro_fisico_material_id_material) "
                    + "VALUES (?, ?, ?, ?, ?)";

    String sqlStock = "UPDATE libro_fisico SET stock = stock - 1 "
                    + "WHERE material_id_material = ?";

    try (Connection con =ConexionBD.conectar()) {

        con.setAutoCommit(false);

        try (PreparedStatement psPrestamo = con.prepareStatement(sqlPrestamo)) {

            psPrestamo.setDate(1,java.sql.Date.valueOf(prestamo.getFechaPrestamo()));
            psPrestamo.setDate(2,java.sql.Date.valueOf(prestamo.getFechaDevolucion()));
            psPrestamo.setBoolean(3,prestamo.isDevuelto());
            psPrestamo.setInt(4,prestamo.getUsuario().getId());
            psPrestamo.setInt(5,prestamo.getLibro().getId());
            psPrestamo.executeUpdate();

        }try (PreparedStatement psStock =con.prepareStatement(sqlStock)) {

            psStock.setInt(1,prestamo.getLibro().getId());
            psStock.executeUpdate();
        }

        con.commit();

        return true;

    } catch (SQLException e) {

        System.out.println("Error al registrar préstamo: "+ e.getMessage());

        return false;
    }

    }
    
    @Override
    public List<Prestamo> listar() {

    List<Prestamo> prestamos =
            new ArrayList<>();

    String sql ="SELECT * FROM prestamo p " +
                "INNER JOIN usuario u " +
                "ON p.usuario_id_usuario = u.id_usuario " +
                "INNER JOIN libro_fisico l " +
                "ON p.libro_fisico_material_id_material = l.material_id_material " +
                "INNER JOIN material m " +
                "ON l.material_id_material = m.id_material";

    try (Connection con = ConexionBD.conectar();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Usuario usuario = new Usuario(rs.getInt("id_usuario"),rs.getString("nombre"),
                            rs.getString("correo")) {

                @Override
                public String getTipoUsuario() {
                    return "Usuario";
                }
            };

            LibroFisico libro =
                    new LibroFisico(
                            rs.getInt("id_material"),
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getString("categoria"),
                            rs.getString("isbn"),
                            rs.getInt("anio_publicacion"),
                            rs.getBoolean("disponible"),
                            rs.getInt("stock"),
                            rs.getString("ubicacion")
                        );

            Prestamo prestamo =
                    new Prestamo(
                            rs.getInt("id_prestamo"),usuario,libro,
                            rs.getDate("fecha_prestamo").toLocalDate(),
                            rs.getDate("fecha_devolucion").toLocalDate(),
                            rs.getBoolean("devuelto")
                    );

            prestamos.add(prestamo);
        }

    } catch (SQLException e) {

        System.out.println(
                "Error al listar préstamos: "
                        + e.getMessage());

    }

    return prestamos;
    }
  
    @Override
    public Prestamo buscar(int id) {

      String sql = "SELECT * FROM prestamo p " +
              "INNER JOIN usuario u " +
              "ON p.usuario_id_usuario = u.id_usuario " +
              "INNER JOIN libro_fisico l " +
              "ON p.libro_fisico_material_id_material = l.material_id_material " +
              "INNER JOIN material m " +
              "ON l.material_id_material = m.id_material " +
              "WHERE p.id_prestamo = ?";

      try (Connection con = ConexionBD.conectar();
          PreparedStatement ps = con.prepareStatement(sql)) {

          ps.setInt(1, id);
          ResultSet rs = ps.executeQuery();

          if (rs.next()) {

              Usuario usuario =
                      new Usuario(rs.getInt("id_usuario"),rs.getString("nombre"),
                                  rs.getString("correo")) {

                              @Override
                              public String getTipoUsuario() {
                                  return "Usuario";
                              }
                          };

              LibroFisico libro =
                      new LibroFisico(
                              rs.getInt("id_material"),
                              rs.getString("titulo"),
                              rs.getString("autor"),
                              rs.getString("categoria"),
                              rs.getString("isbn"),
                              rs.getInt("anio_publicacion"),
                              rs.getBoolean("disponible"),
                              rs.getInt("stock"),
                              rs.getString("ubicacion")
                      );

              return new Prestamo(rs.getInt("id_prestamo"),usuario,libro,
                         rs.getDate("fecha_prestamo").toLocalDate(),
                         rs.getDate("fecha_devolucion").toLocalDate(),
                         rs.getBoolean("devuelto"));
          }

      } catch (SQLException e) {

          System.out.println("Error al buscar préstamo: "+ e.getMessage());

      }

      return null;

    }
  
    @Override
    public boolean actualizar(Prestamo prestamo) {

        throw new UnsupportedOperationException(
                "La actualización directa de préstamos no está permitida.");
    }

    @Override
      public boolean eliminar(int idPrestamo) {

        String sqlBuscar ="SELECT devuelto,libro_fisico_material_id_material "
                        + "FROM prestamo WHERE id_prestamo = ?";

        String sqlActualizarStock ="UPDATE libro_fisico SET stock = stock + 1 "
                        + "WHERE material_id_material = ?";

        String sqlEliminar ="DELETE FROM prestamo WHERE id_prestamo = ?";

        try (Connection con = ConexionBD.conectar()) {

            con.setAutoCommit(false);

            boolean devuelto;
            int idLibro;

            try (PreparedStatement psBuscar = con.prepareStatement(sqlBuscar)) {

                psBuscar.setInt(1, idPrestamo);
                ResultSet rs = psBuscar.executeQuery();

                if (!rs.next()) {
                    throw new IllegalStateException("El préstamo no existe");
                }

                devuelto =rs.getBoolean("devuelto");
                idLibro =rs.getInt("libro_fisico_material_id_material");
            }

            if (!devuelto) {
                try (PreparedStatement psStock =con.prepareStatement(sqlActualizarStock)) {

                    psStock.setInt(1, idLibro);
                    psStock.executeUpdate();
                }
            } try (PreparedStatement psEliminar =con.prepareStatement(sqlEliminar)) {

                psEliminar.setInt(1, idPrestamo);
                psEliminar.executeUpdate();
            }

            con.commit();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al eliminar préstamo: "+ e.getMessage());

            return false;
        }
    }
  
  
    public boolean registrarDevolucion(int idPrestamo) {

      String sqlValidar ="SELECT * FROM prestamo WHERE id_prestamo = ?";

      String sqlActualizarPrestamo ="UPDATE prestamo SET devuelto = true "
              + "WHERE id_prestamo = ?";

      String sqlActualizarStock = "UPDATE libro_fisico SET stock = stock + 1 "
              + "WHERE material_id_material = ?";

      try (Connection con = ConexionBD.conectar()) {

          con.setAutoCommit(false);
          int idLibro;

          try (PreparedStatement psValidar =con.prepareStatement(sqlValidar)) {

              psValidar.setInt(1, idPrestamo);
              ResultSet rs = psValidar.executeQuery();

              if (!rs.next()) {
                  throw new IllegalStateException("El préstamo no existe");
              }

              if (rs.getBoolean("devuelto")) {
                  throw new IllegalStateException("El material ya fue devuelto");
              }

              idLibro = rs.getInt("libro_fisico_material_id_material");
          }

          try (PreparedStatement psPrestamo = con.prepareStatement(sqlActualizarPrestamo)) {

              psPrestamo.setInt(1, idPrestamo);
              psPrestamo.executeUpdate();
          }

          try (PreparedStatement psStock = con.prepareStatement(sqlActualizarStock)) {

              psStock.setInt(1, idLibro);
              psStock.executeUpdate();
          }

          con.commit();

          return true;

      } catch (SQLException e) {

          System.out.println("Error al registrar devolución: "+ e.getMessage());

          return false;
      }
    }
  
 }
