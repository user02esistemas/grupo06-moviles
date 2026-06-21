package DAO;

import android.util.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import DTO.SocioDTO;


public class SocioDAO {


    public List<SocioDTO> listarSocios() {
        Connection conexion = ConexionBD.getInstancia().getConexion();
        List<SocioDTO> lista = new ArrayList<>();

        if (conexion != null) {
            String sql = "SELECT s.id, s.nombre, s.apellido, s.dni, " +
                    "       s.email, s.telefono, s.fechaRegistro, " +
                    "       s.numeroCarnet, s.limite_prestamos, " +
                    "       e.valor AS estado " +
                    "FROM socio AS s " +
                    "INNER JOIN estado AS e ON s.idEstado = e.id " +
                    "ORDER BY s.apellido, s.nombre";
            try(PreparedStatement query = conexion.prepareStatement(sql)) {
                try(ResultSet resultado = query.executeQuery()){
                    while (resultado.next()) {
                        SocioDTO dto = new SocioDTO();
                        dto.setId(resultado.getInt("id"));
                        dto.setNombre(resultado.getString("nombre"));
                        dto.setApellido(resultado.getString("apellido"));
                        dto.setDni(resultado.getString("dni"));
                        dto.setEmail(resultado.getString("email"));
                        dto.setTelefono(resultado.getString("telefono"));
                        dto.setFechaRegistro(resultado.getString("fechaRegistro"));
                        dto.setNumeroCarnet(resultado.getString("numeroCarnet"));
                        dto.setLimitePrestamos(resultado.getInt("limite_prestamos"));
                        dto.setEstado(resultado.getString("estado"));
                        lista.add(dto);
                    }
                }

                Log.d("CRUD", "Socios listados: " + lista.size());

            } catch (Exception e) {
                Log.e("CRUD", "Error al listar socios: " + e.getMessage());
            }
        }

        return lista;
    }

    public SocioDTO buscarSocio(int idSocio) {
        Connection conexion = ConexionBD.getInstancia().getConexion();

        SocioDTO dto = null;

        if (conexion != null) {
            String sql = "SELECT s.id, s.nombre, s.apellido, s.dni, s.email, " +
                    "s.telefono, s.numeroCarnet, s.limite_prestamos, " +
                    "s.idEstado, es.valor AS estado " +
                    "FROM socio s " +
                    "INNER JOIN estado es ON s.idEstado = es.id " +
                    "WHERE s.id = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)) {

                query.setInt(1, idSocio);
                try( ResultSet resultado = query.executeQuery()){
                    if (resultado.next()) {
                        dto = new SocioDTO();
                        dto.setId(resultado.getInt("id"));
                        dto.setNombre(resultado.getString("nombre"));
                        dto.setApellido(resultado.getString("apellido"));
                        dto.setDni(resultado.getString("dni"));
                        dto.setEmail(resultado.getString("email"));
                        dto.setTelefono(resultado.getString("telefono"));
                        dto.setNumeroCarnet(resultado.getString("numeroCarnet"));
                        dto.setLimitePrestamos(resultado.getInt("limite_prestamos"));
                        dto.setIdEstado(resultado.getInt("idEstado"));
                        dto.setEstado(resultado.getString("estado"));
                    }
                }
            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener socio: " + e.getMessage());
            }
        }
        return dto;
    }

    public int actualizarSocio(int idSocio, SocioDTO dto) {
        Connection conexion = ConexionBD.getInstancia().getConexion();
        int filas = -1;

        if (conexion != null) {
            String sql = "UPDATE socio SET nombre = ?, apellido = ?, dni = ?, " +
                    "email = ?, telefono = ?, numeroCarnet = ?, limite_prestamos = ?, " +
                    "idEstado = ? WHERE id = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)) {

                query.setString(1, dto.getNombre());
                query.setString(2, dto.getApellido());
                query.setString(3, dto.getDni());
                query.setString(4, dto.getEmail());
                query.setString(5, dto.getTelefono());
                query.setString(6, dto.getNumeroCarnet());
                query.setInt(7, dto.getLimitePrestamos());
                query.setInt(8, dto.getIdEstado());
                query.setInt(9, idSocio);
                filas = query.executeUpdate();
                Log.d("CRUD", "Socio actualizado correctamente");
            } catch (Exception e) {
                Log.e("CRUD", "Error al actualizar socio: " + e.getMessage());
            }
        }
        return filas;
    }

    public int eliminarSocio(int idSocio) {
        Connection conexion = ConexionBD.getInstancia().getConexion();
        int filas = -1;

        if (conexion != null) {
            String sql = "DELETE FROM socio WHERE id = ?";
            try( PreparedStatement query = conexion.prepareStatement(sql)) {


                query.setInt(1, idSocio);
                filas = query.executeUpdate();
                Log.d("CRUD", "Socio eliminado correctamente");
            } catch (Exception e) {
                Log.e("CRUD", "Error al eliminar socio: " + e.getMessage());
            }
        }
        return filas;
    }

    public boolean registrarSocio(SocioDTO dto) {
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if (conexion != null) {
            String sql = "INSERT INTO socio (nombre, apellido, dni, email, telefono, " +
                    "fechaRegistro, limite_prestamos, idEstado) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            String sqlUpdate = "UPDATE socio SET numeroCarnet = ? WHERE id = ?";
            try {

                conexion.setAutoCommit(false);
                java.sql.Date fecha = new java.sql.Date(System.currentTimeMillis());
                int idGenerado = -1;

                try(PreparedStatement query = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                    query.setString(1, dto.getNombre());
                    query.setString(2, dto.getApellido());
                    query.setString(3, dto.getDni());
                    query.setString(4, dto.getEmail());
                    query.setString(5, dto.getTelefono());
                    query.setDate(6, fecha);
                    query.setInt(7, dto.getLimitePrestamos());
                    query.setInt(8, dto.getIdEstado()); // id del estado "activo" de SOC

                    query.executeUpdate();

                    try(ResultSet generado = query.getGeneratedKeys()){
                        if (generado.next()) {
                            idGenerado = generado.getInt(1);
                        }
                    }
                }
                if(idGenerado != -1){
                    String carnet = String.format("SOC-%05d", idGenerado);
                    try(PreparedStatement queryUpdate = conexion.prepareStatement(sqlUpdate)){
                        queryUpdate.setString(1, carnet);
                        queryUpdate.setInt(2, idGenerado);
                        queryUpdate.executeUpdate();
                    }

                    conexion.commit();
                    Log.d("CRUD", "Socio registrado con éxito");
                    return true;
                }else {
                    conexion.rollback();
                    Log.e("CRUD", "No se pudo generar el ID del socio.");
                }


            } catch (Exception e) {
                try { conexion.rollback(); } catch (Exception ex) { }
                Log.e("CRUD", "Error al registrar socio: " + e.getMessage());
                return false;
            }finally {
                try { conexion.setAutoCommit(true); } catch (Exception ex) { }
            }
        }
        return false;
    }

    public SocioDTO obtenerSocio(int idSocio){

        Connection conexion = ConexionBD.getInstancia().getConexion();

        String sql =
                "SELECT id, nombre, apellido, dni, numeroCarnet " +
                        "FROM socio " +
                        "WHERE id = ?";

        if(conexion != null){

            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setInt(1, idSocio);

                try(ResultSet resultado = query.executeQuery()){

                    if(resultado.next()){

                        SocioDTO socio = new SocioDTO();

                        socio.setId(resultado.getInt("id"));
                        socio.setNombre(resultado.getString("nombre"));
                        socio.setApellido(resultado.getString("apellido"));
                        socio.setDni(resultado.getString("dni"));
                        socio.setNumeroCarnet(resultado.getString("numeroCarnet"));

                        return socio;
                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener socio: " + e.getMessage());
            }
        }

        return null;
    }

}