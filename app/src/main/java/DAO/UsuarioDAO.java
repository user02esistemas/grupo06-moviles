package DAO;

import android.util.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import DTO.UsuarioDTO;

public class UsuarioDAO {
    public boolean crearCuenta(int idPersonal, UsuarioDTO dto){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if(conexion != null){
            String sql = "INSERT INTO usuario (idEmpleado, username, passwordHash, rol, idEstado) VALUES (?,?,?,?,?)";

            try(PreparedStatement query = conexion.prepareStatement(sql)){
                query.setInt(1, idPersonal);
                query.setString(2, dto.getUsername());
                query.setString(3, dto.getPasswordHash());
                query.setString(4, dto.getRol());
                query.setInt(5,22);

                query.executeUpdate();

                Log.d("CRUD", "Cuenta de usuario creada con éxito");
                return true;
            } catch (Exception e) {
                Log.e("CRUD", "Error al crear cuenta: " + e.getMessage());
                return false;
            }

        }
        return false;
    }

    public boolean comprobarCredenciales(String username, String contra){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        boolean confirmar = false;

        if(conexion != null){
            String sql = "SELECT passwordHash FROM usuario WHERE username = ?";

            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setString(1,username);

                try(ResultSet resultado = query.executeQuery()){
                    if(resultado.next()){
                        if(resultado.getString("passwordHash").equals(contra)){
                            confirmar = true;
                            Log.d("LOGIN", "¡Credenciales correctas! Bienvenido Administrador.");

                        }else {
                            confirmar = false;
                            Log.d("LOGIN", "Credenciales incorrectas.");
                        }

                    }else {
                        Log.d("LOGIN", "Usuario no encontrado.");
                    }
                }


            } catch (Exception e) {
                Log.e("LOGIN", "Error en el login: " + e.getMessage());
            }
        }
        return confirmar;
    }

    public int actualizarDatos(int idPersonal,UsuarioDTO dto){
        Connection conexion = ConexionBD.getInstancia().getConexion();


        if(conexion != null){
            try{

                if(dto.getPasswordHash().isEmpty()){
                    String sql = "UPDATE  usuario SET username = ?, rol = ?, idEstado = ? WHERE id = ?";
                    try(PreparedStatement query = conexion.prepareStatement(sql)){
                        query.setString(1, dto.getUsername());
                        query.setString(2, dto.getRol());
                        query.setInt(3, dto.getIdEstadoUs());
                        query.setInt(4, idPersonal);

                        Log.d("CRUD", "Cuenta de usuario actualizada con éxito (sin clave)");
                        return query.executeUpdate();
                    }

                }else{

                    String sql = "UPDATE  usuario SET username = ?, passwordHash = ?, rol = ?, idEstado = ? WHERE id = ?";
                    try(PreparedStatement query = conexion.prepareStatement(sql)){
                        query.setString(1, dto.getUsername());
                        query.setString(2, dto.getPasswordHash());
                        query.setString(3, dto.getRol());
                        query.setInt(4, dto.getIdEstadoUs());
                        query.setInt(5, idPersonal);
                        Log.d("CRUD", "Cuenta de usuario actualizada con éxito (con clave)");
                        return query.executeUpdate();
                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al actualizar cuenta: " + e.getMessage());
            }

        }
        return -1;
    }

    public  int eliminarUsuario(int idPersonal){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if(conexion !=null){
            String sql = "DELETE FROM usuario  WHERE idEmpleado = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setInt(1, idPersonal);
                Log.d("CRUD", "Cuenta de usuario eliminada con éxito");
                return query.executeUpdate();

            } catch (Exception e) {
                Log.e("CRUD", "Error al eliminar cuenta: " + e.getMessage());
            }
        }
        return -1;
    }
}
