package DAO;

import android.util.Log;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import DTO.CategoriaDTO;

public class CategoriaDAO {
    public List<CategoriaDTO> mostrarCat(){
        Connection conexion  = ConexionBD.getInstancia().getConexion();
        List<CategoriaDTO> lista = new ArrayList<>();

        if(conexion != null){
            String sql = "SELECT * FROM categoria ";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                try(ResultSet resultado = query.executeQuery()){
                    while(resultado.next()){
                        CategoriaDTO cate = new CategoriaDTO();
                        cate.setIdCategoria(resultado.getInt("id"));
                        cate.setNombre(resultado.getString("nombre"));
                        cate.setTarifa_retraso(resultado.getBigDecimal("tarifa_retraso"));
                        cate.setTarifa_dano(resultado.getBigDecimal("tarifa_daño"));
                        cate.setTarifa_perdida(resultado.getBigDecimal("tarifa_perdida"));
                        lista.add(cate);
                    }
                }

            } catch (Exception e) {
                Log.e("CRUD", "Error al obtener categorias: " + e.getMessage());
            }
        }
        return lista;
    }

    public int insertarCategoria(CategoriaDTO cate){
        Connection conexion = ConexionBD.getInstancia().getConexion();
        if(conexion != null){
            String sql = "INSERT INTO categoria (nombre, tarifa_retraso, tarifa_daño, tarifa_perdida) VALUES (?,?,?,? )";
            try(PreparedStatement query = conexion.prepareStatement(sql)){

                query.setString(1, cate.getNombre());
                query.setBigDecimal(2, cate.getTarifa_retraso());
                query.setBigDecimal(3, cate.getTarifa_dano());
                query.setBigDecimal(4, cate.getTarifa_perdida());

                return query.executeUpdate();

            } catch (Exception e) {
                Log.e("CRUD", "Error al insertar categoria: " + e.getMessage());
            }
        }
        return -1;
    }



}
