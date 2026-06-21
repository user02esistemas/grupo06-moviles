package DAO;

import android.util.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DTO.UbicacionDTO;

public class UbicacionDAO {

    public List<String> listarPasillosUnicos() {
        Connection conexion = ConexionBD.getInstancia().getConexion();
        List<String> lista = new ArrayList<>();
        if (conexion != null) {
            // Usamos DISTINCT para que "Pasillo A" no salga 5 veces si tiene 5 estantes
            String sql = "SELECT DISTINCT pasillo FROM ubicacion";
            try (PreparedStatement query = conexion.prepareStatement(sql);
                 ResultSet resultado = query.executeQuery()) {

                while (resultado.next()) {
                    lista.add(resultado.getString("pasillo"));
                }
            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener pasillos: " + e.getMessage());
            }
        }
        return lista;
    }
    public List<UbicacionDTO> listarEstantesPorPasillo(String pasilloSeleccionado) {
        Connection conexion = ConexionBD.getInstancia().getConexion();
        List<UbicacionDTO> lista = new ArrayList<>();
        if (conexion != null) {

            String sql = "SELECT id, estante FROM ubicacion WHERE pasillo = ?";
            try (PreparedStatement query = conexion.prepareStatement(sql)) {

                query.setString(1, pasilloSeleccionado);

                try (ResultSet resultado = query.executeQuery()) {
                    while (resultado.next()) {
                        UbicacionDTO ubi = new UbicacionDTO();
                        ubi.setIdUbicacion(resultado.getInt("id"));
                        ubi.setEstante(resultado.getString("estante"));
                        lista.add(ubi);
                    }
                }
            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener estantes: " + e.getMessage());
            }
        }
        return lista;
    }

    public int insertarUbicacion(UbicacionDTO ubi){
        Connection conexion = ConexionBD.getInstancia().getConexion();

        if(conexion != null){
            String sql = "INSERT INTO ubicacion (pasillo, estante) VALUES (?, ? )";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setString(1, ubi.getPasillo());
                query.setString(2, ubi.getEstante());

                return query.executeUpdate();

            } catch (Exception e) {
                Log.e("CRUD", "Error al insertar ubicacion: " + e.getMessage());
            }

        }
        return -1;
    }
}
