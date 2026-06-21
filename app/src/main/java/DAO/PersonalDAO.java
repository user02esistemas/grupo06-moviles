package DAO;



import android.util.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import DTO.PersonalDTO;
import DTO.UsuarioDTO;

public class PersonalDAO {
    public int insertarPersonal(PersonalDTO dto){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        int idGenerado = -1;
        if(conexion != null){
            String sql = "INSERT INTO empleado (nombre, apellido, dni, fechaRegistro, idEstado)" +
                    " VALUES (?,?,?,?,?) ";
            try( PreparedStatement query = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){



                java.sql.Date fecha = new java.sql.Date(System.currentTimeMillis());

                query.setString(1, dto.getNombre());
                query.setString(2, dto.getApellido());
                query.setString(3, dto.getDni());
                query.setDate(4, fecha);
                query.setInt(5,17);

                query.executeUpdate();

                ResultSet generado = query.getGeneratedKeys();
                if(generado.next()){
                    idGenerado = generado.getInt(1);
                }

                Log.d("CRUD", "Personal guardado con éxito. ID asignado: " + idGenerado);
            } catch (Exception e) {
                Log.e("CRUD", "Error al insertar personal: " + e.getMessage());
            }
        }

        return idGenerado;

    }

    public List<PersonalDTO> listarPersonal(){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        List<PersonalDTO> lista = new ArrayList<>();

        if(conexion != null){
            String sql = "SELECT e.id, e.nombre, e.apellido, u.rol, es.valor FROM `empleado` as e\n" +
                    "inner JOIN `estado` as es ON e.idEstado = es.id\n" +
                    "inner JOIN `usuario` as u on e.id = u.idEmpleado";
            try(PreparedStatement query = conexion.prepareStatement(sql)){


                try( ResultSet resultado = query.executeQuery()){
                    while(resultado.next()){
                        PersonalDTO per = new PersonalDTO();
                        per.setIdEmpleado(resultado.getInt("id"));
                        per.setNombre(resultado.getString("nombre"));
                        per.setApellido(resultado.getString("apellido"));
                        per.setRolS(resultado.getString("rol"));
                        per.setEstado(resultado.getString("valor"));

                        lista.add(per);
                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener al personal: " + e.getMessage());
            }
        }

        return lista;
    }

    public PersonalDTO buscarPer(int idPersonal){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        PersonalDTO dto = null;

        if(conexion != null){
            String sql = "SELECT \n" +
                    "    e.nombre, \n" +
                    "    e.apellido, \n" +
                    "    e.dni, \n" +
                    "    us.username, \n" +
                    "    us.rol, \n" +
                    "    es_em.valor AS estado_empleado, \n" +
                    "    es_us.valor AS estado_usuario \n" +
                    "FROM empleado AS e \n" +
                    "INNER JOIN usuario AS us ON e.id = us.idEmpleado\n" +
                    "INNER JOIN estado as es_em ON e.idEstado = es_em.id\n" +
                    "INNER JOIN estado as es_us ON us.idEstado = es_us.id\n" +
                    "WHERE e.id = ?";

            try( PreparedStatement query = conexion.prepareStatement(sql)){

                query.setInt(1,idPersonal);

                try(ResultSet resultado = query.executeQuery()){
                    if(resultado.next()){
                        dto = new PersonalDTO();
                        dto.setNombre(resultado.getString("nombre"));
                        dto.setApellido(resultado.getString("apellido"));
                        dto.setDni(resultado.getString("dni"));
                        dto.setEstado(resultado.getString("estado_empleado"));

                        UsuarioDTO usuDTO = new UsuarioDTO();
                        usuDTO.setUsername(resultado.getString("username"));
                        usuDTO.setEstadoUs(resultado.getString("estado_usuario"));
                        usuDTO.setRol(resultado.getString("rol"));

                        dto.setCuentaUsuario(usuDTO);

                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener al personal: " + e.getMessage());
            }
        }
        return dto;
    }

    public int actualizarPersonal(int idPersonal, PersonalDTO dto){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        int fila = -1;
        if(conexion != null){
            String sql = "UPDATE empleado SET nombre = ?, apellido = ?, dni = ? , idEstado = ? " +
                    " WHERE id = ? ";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setString(1, dto.getNombre());
                query.setString(2, dto.getApellido());
                query.setString(3, dto.getDni());
                query.setInt(4, dto.getIdEstado());
                query.setInt(5,idPersonal);

                fila = query.executeUpdate();


                Log.d("CRUD", "Personal actualizado con éxito.");
            } catch (Exception e) {
                Log.e("CRUD", "Error al actualizar personal: " + e.getMessage());
            }
        }

        return fila;
    }

    public int EliminarPersonal(int idPersonal){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        int fila = -1;
        if(conexion != null){
            String sql = "DELETE FROM empleado  WHERE id = ? ";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setInt(1,idPersonal);

                fila = query.executeUpdate();

                Log.d("CRUD", "Personal eliminado con éxito.");
            } catch (Exception e) {
                Log.e("CRUD", "Error al eliminar personal: " + e.getMessage());
            }
        }

        return fila;
    }


}
