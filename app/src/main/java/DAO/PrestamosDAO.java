package DAO;

import android.util.Log;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import DTO.EjemplarDTO;
import DTO.EstadoDTO;
import DTO.LibroDTO;
import DTO.PrestamoDTO;
import DTO.SocioDTO;
import DTO.UbicacionDTO;

public class PrestamosDAO {
    public boolean crearPrestamo(PrestamoDTO prestamo) {
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if (conexion != null) {
            String sql = "INSERT INTO prestamo (idSocio, idEmpleado, idEjemplar, " +
                    "fechaPrestamo, fechaVencimiento, idEstado ) " +
                        "VALUES (?,?,?,?,?,?)";

            try(PreparedStatement query = conexion.prepareStatement(sql)){
                java.sql.Date fechaPrestamo = new Date(System.currentTimeMillis());
                java.sql.Date fechaVencimiento = new Date(prestamo.getFechaVencimiento().getTime());

                query.setInt(1, prestamo.getSocio().getId());
                query.setInt(2, prestamo.getEmpleado().getIdUsuario());
                query.setInt(3, prestamo.getEjemplar().getIdEjemplar());
                query.setDate(4, fechaPrestamo);
                query.setDate(5,fechaVencimiento);
                query.setInt(6,1);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return false;
    }

    public boolean ejemplarPrestado(int idEjemplar){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if(conexion != null){
            String sql = "UPDATE ejemplar SET idEstado = 14 " +
                    " WHERE id = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)){
                query.setInt(1, idEjemplar);
                query.executeUpdate();
                return true;
            } catch (Exception e) {
                Log.e("CRUD", "Error al actualizar el estado del ejemplar: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    public List<PrestamoDTO> listarPrestamos(){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        List<PrestamoDTO> listaPrestamo = new ArrayList<>();

        String sql = "SELECT P.id, P.fechaVencimiento, P.fechaPrestamo, P.fechaDevolucion, " +
                "A.valor, U.pasillo, U.estante, E.codigoBarras, L.titulo, L.autor, " +
                "S.nombre, S.apellido " +
                "FROM prestamo AS P " +
                "INNER JOIN socio AS S ON P.idSocio = S.id " +
                "INNER JOIN ejemplar AS E ON P.idEjemplar = E.id " +
                "INNER JOIN libro AS L ON E.idLibro = L.id " +
                "INNER JOIN ubicacion AS U ON E.idUbicacion = U.id " +
                "INNER JOIN estado AS A ON A.id = P.idEstado";

        if(conexion != null){
            try(PreparedStatement query = conexion.prepareStatement(sql)){
                try (ResultSet resultado = query.executeQuery()) {
                    while(resultado.next()){
                        PrestamoDTO prestamo = new PrestamoDTO();
                        prestamo.setIdPrestamo(resultado.getInt("id"));
                        prestamo.setFechaVencimiento(resultado.getDate("fechaVencimiento"));
                        prestamo.setFechaPrestamo(resultado.getDate("fechaPrestamo"));
                        prestamo.setFechaDevolucion(resultado.getDate("fechaDevolucion"));

                        EstadoDTO estado = new EstadoDTO();
                        estado.setValor(resultado.getString("valor"));
                        prestamo.setEstado(estado);

                        UbicacionDTO ubicacion = new UbicacionDTO();
                        ubicacion.setPasillo(resultado.getString("pasillo"));
                        ubicacion.setEstante(resultado.getString("estante"));

                        LibroDTO libro = new LibroDTO();
                        libro.setTitulo(resultado.getString("titulo"));
                        libro.setAutor(resultado.getString("autor"));

                        EjemplarDTO ejemplar = new EjemplarDTO();
                        ejemplar.setCodigoBarras(resultado.getString("codigoBarras"));
                        ejemplar.setUbicacion(ubicacion);
                        ejemplar.setLibro(libro);


                        SocioDTO socio = new SocioDTO();
                        socio.setNombre(resultado.getString("nombre"));
                        socio.setApellido(resultado.getString("apellido"));

                        prestamo.setEjemplar(ejemplar);
                        prestamo.setSocio(socio);

                        listaPrestamo.add(prestamo);
                    }
                }
            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener prestamos: " + e.getMessage());
            }
        }

        return  listaPrestamo;
    }

    public List<PrestamoDTO> historialSocio(int idSocio){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        List<PrestamoDTO> listaPrestamo = new ArrayList<>();

        String sql = "SELECT P.id, P.fechaPrestamo, P.fechaVencimiento, " +
                "P.fechaDevolucion, ES.valor, E.codigoBarras, " +
                "L.titulo, L.autor " +
                "FROM prestamo P " +
                "INNER JOIN ejemplar E ON P.idEjemplar = E.id " +
                "INNER JOIN libro L ON E.idLibro = L.id " +
                "INNER JOIN estado ES ON P.idEstado = ES.id " +
                "WHERE P.idSocio = ? " +
                "ORDER BY P.fechaPrestamo DESC";

        if(conexion != null){
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setInt(1, idSocio);

                try(ResultSet resultado = query.executeQuery()){

                    while(resultado.next()){

                        PrestamoDTO prestamo = new PrestamoDTO();

                        prestamo.setIdPrestamo(resultado.getInt("id"));
                        prestamo.setFechaPrestamo(resultado.getDate("fechaPrestamo"));
                        prestamo.setFechaVencimiento(resultado.getDate("fechaVencimiento"));
                        prestamo.setFechaDevolucion(resultado.getDate("fechaDevolucion"));

                        EstadoDTO estado = new EstadoDTO();
                        estado.setValor(resultado.getString("valor"));

                        LibroDTO libro = new LibroDTO();
                        libro.setTitulo(resultado.getString("titulo"));
                        libro.setAutor(resultado.getString("autor"));

                        EjemplarDTO ejemplar = new EjemplarDTO();
                        ejemplar.setCodigoBarras(resultado.getString("codigoBarras"));
                        ejemplar.setLibro(libro);

                        prestamo.setEstado(estado);
                        prestamo.setEjemplar(ejemplar);

                        listaPrestamo.add(prestamo);
                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener historial: " + e.getMessage());
            }
        }

        return listaPrestamo;
    }



}
