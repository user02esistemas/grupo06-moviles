package DAO;

import android.util.Log;

import java.sql.*;
import java.math.BigDecimal;
import DTO.MultaDTO;
import DTO.PagoDTO;

public class DevolucionDAO {

    public boolean prestamoVencido(int idPrestamo){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        if(conexion != null){
            String sql = "UPDATE prestamo SET idEstado = ?  " +
                    " WHERE id = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)){
                query.setInt(1, 3);
                query.setInt(2, idPrestamo);

                int filas = query.executeUpdate();
                return filas > 0;

            } catch (Exception e) {
                Log.e("CRUD", "Error al registrar vencimiento: " + e.getMessage());
                return false;
            }
        }
        return  false;
    }

    public boolean registrarDevolucion(int prestamo){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        if(conexion != null){
            String sql = "UPDATE prestamo SET fechaDevolucion = ?, " +
                    " idEstado = ?  " +
                    " WHERE id = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)){
                java.sql.Date fechaDevolucion = new Date(System.currentTimeMillis());

                query.setDate(1, fechaDevolucion);
                query.setInt(2, 2);
                query.setInt(3, prestamo);
                int filas = query.executeUpdate();
                return filas > 0;

            } catch (Exception e) {
                Log.e("CRUD", "Error al registrar devolucion: " + e.getMessage());
                return false;
            }
        }

        return  false;
    }

    public boolean registrarMulta(MultaDTO multa) {
        Connection conexion = ConexionBD.getInstancia().getConexion();
        if (conexion != null) {
            String sql = "INSERT INTO multa ( idPrestamo, monto, idMotivo, fechaGeneracion, " +
                    " idEstado ) VALUES (?,?,?,?,?)";
            try (PreparedStatement query = conexion.prepareStatement(sql)) {
                java.sql.Date fechaGeneracion = new Date(System.currentTimeMillis());

                query.setInt(1, multa.getPrestamo().getIdPrestamo());
                query.setBigDecimal(2, multa.getMonto());
                query.setInt(3, multa.getMotivo().getIdEstado());
                query.setDate(4, fechaGeneracion);
                query.setInt(5, 4);

                int filas = query.executeUpdate();
                return filas > 0;

            } catch (Exception e) {
                Log.e("CRUD", "Error al registrar multa: " + e.getMessage());
                return false;
            }
        }

        return false;
    }

    public boolean recepcionEjemplar (int idEstadoEjemplar, int idPrestamo){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if(conexion != null){
            String sql = "UPDATE ejemplar AS E " +
                    " INNER JOIN prestamo AS P ON E.id = P.idEjemplar " +
                    " SET E.idEstado = ? " +
                    " WHERE P.id = ? ";
            try(PreparedStatement query = conexion.prepareStatement(sql)){
                query.setInt(1, idEstadoEjemplar);
                query.setInt(2, idPrestamo);
                int filas = query.executeUpdate();

                return filas > 0;
            } catch (Exception e) {
                Log.e("CRUD", "Error al actualizar el estado del ejemplar: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    public boolean registrarPago(PagoDTO pago){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if(conexion != null){
            String sql = "INSERT INTO pago (idMulta, idEmpleado, montoPagado, " +
                    " fechaPago, metodoPago )" +
                    " VALUES (?,?,?,?,?)";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                java.sql.Date fechaPago = new Date(System.currentTimeMillis());


                query.setInt(1,pago.getMulta().getIdMulta());
                query.setInt(2, pago.getEmpleado().getIdEmpleado());
                query.setBigDecimal(3, pago.getMontoPago());
                query.setDate(4,fechaPago);
                query.setString(5, pago.getMetodoPago());

                int filas = query.executeUpdate();
                return filas > 0;

            } catch (Exception e) {
                Log.e("CRUD", "Error al actualizar el estado del ejemplar: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    public boolean actualizarMulta(int idMulta){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        if(conexion != null){
            String sql = "UPDATE multa SET idEstado = ?  " +
                    " WHERE id = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)){
                query.setInt(1, 5);
                query.setInt(2, idMulta);

                int filas = query.executeUpdate();
                return filas > 0;

            } catch (Exception e) {
                Log.e("CRUD", "Error al actualizar multa    : " + e.getMessage());
                return false;
            }
        }
        return  false;
    }

    public BigDecimal deudaPendienteSocio(int idSocio){

        Connection conexion = ConexionBD.getInstancia().getConexion();

        String sql =
                "SELECT COALESCE(SUM(M.monto),0) AS deuda " +
                        "FROM multa M " +
                        "INNER JOIN prestamo P ON M.idPrestamo = P.id " +
                        "WHERE P.idSocio = ? " +
                        "AND M.idEstado = 4";

        if(conexion != null){

            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setInt(1, idSocio);

                try(ResultSet resultado = query.executeQuery()){

                    if(resultado.next()){
                        return resultado.getBigDecimal("deuda");
                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener deuda: " + e.getMessage());
            }
        }

        return BigDecimal.ZERO;
    }

}
