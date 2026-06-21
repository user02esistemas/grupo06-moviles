package DAO;

import android.util.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DTO.EstadoDTO;

public class EstadoDAO {
    public List<EstadoDTO> listarEstadoCodigo(String codigo){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        List<EstadoDTO> listaEst = new ArrayList<>();

        if(conexion != null){
            String sql = "SELECT id, codigo,valor  FROM `estado` \n" +
                    "WHERE codigo = ?";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setString(1,codigo);

                try(ResultSet resultado = query.executeQuery()){
                    while(resultado.next()){
                        EstadoDTO dto = new EstadoDTO();
                        dto.setIdEstado(resultado.getInt("id"));
                        dto.setCodigo(resultado.getString("codigo"));
                        dto.setValor(resultado.getString("valor"));

                        listaEst.add(dto);
                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener los estados: " + e.getMessage());
            }
        }
        return listaEst;
    }
}
