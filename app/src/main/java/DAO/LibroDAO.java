package DAO;

import android.util.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;

import DTO.EjemplarDTO;
import DTO.EstadoDTO;
import DTO.LibroDTO;

public class LibroDAO {
    public int insertarLibro(LibroDTO libro){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        int idGenerado = -1;

        if(conexion != null){
            String sql = "INSERT INTO libro (titulo, autor, isbn, editorial, " +
                    " idFormato, url_imagen, año_pub, idGenero, idCategoria, " +
                    " idEstado, tarifa_retraso, tarifa_daño, tarifa_perdida) " +
                    "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

            try(PreparedStatement query = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

                    query.setString(1, libro.getTitulo());
                    query.setString(2, libro.getAutor());
                    query.setString(3, libro.getIsbn());
                    query.setString(4, libro.getEditorial());
                    query.setInt(5, libro.getFormato().getIdEstado());
                    query.setString(6, libro.getUrl_img());
                    query.setInt(7, libro.getYear_pub());
                    query.setInt(8, libro.getGenero().getIdGenero());
                    query.setInt(9, libro.getCategoria().getIdCategoria());
                    query.setInt(10, 13);
                    query.setBigDecimal(11, libro.getTarifa_retraso());
                    query.setBigDecimal(12, libro.getTarifa_dano());
                    query.setBigDecimal(13, libro.getTarifa_perdida());

                   query.executeUpdate();

                   ResultSet generado = query.getGeneratedKeys();
                   if(generado.next()){
                       idGenerado = generado.getInt(1);
                   }

            } catch (Exception e) {
                Log.e("CRUD", "Error al insertar libro: " + e.getMessage(), e);
            }
        }

        return  idGenerado;
    }

    public boolean insertarEjemplar(EjemplarDTO ejemplar) {
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if(conexion != null){
            String sql = "INSERT INTO ejemplar ( idLibro, codigoBarras, " +
                        " idEstado, idUbicacion) VALUES (?,?,?,?) ";

            try(PreparedStatement query = conexion.prepareStatement(sql)){
                query.setInt(1, ejemplar.getLibro().getIdLibro());
                query.setString(2, ejemplar.getCodigoBarras());
                query.setInt(3, 13);
                query.setInt(4, ejemplar.getUbicacion().getIdUbicacion());
                query.executeUpdate();
                Log.d("CRUD", "Ejemplar creado con éxito");
                return  true;

            } catch (Exception e) {
                Log.e("CRUD", "Error al crear ejemplar: " + e.getMessage());
                return false;
            }
        }
        return false;

    }

    public List<LibroDTO> listarLibros() {
        List<LibroDTO> libros = new ArrayList<>();

        Connection conexion = ConexionBD.getInstancia().getConexion();

        if (conexion != null) {
            String sql = "SELECT * FROM libro ";

            try (PreparedStatement query = conexion.prepareStatement(sql);
                 ResultSet rs = query.executeQuery()) {

                while (rs.next()) {
                    LibroDTO libro = new LibroDTO();

                    libro.setIdLibro(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));

                    EstadoDTO estado = new EstadoDTO();
                    estado.setIdEstado(rs.getInt("idEstado"));

                    libro.setEstado(estado);

                    libros.add(libro);
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al listar libros: " + e.getMessage());
            }
        }

        return libros;
    }

}
