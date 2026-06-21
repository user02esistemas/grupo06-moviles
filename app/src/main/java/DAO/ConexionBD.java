package DAO;

import android.os.StrictMode;
import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static ConexionBD instancia;
    private Connection conexion;
    private  ConexionBD(){
        try{
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            // 1. Cargar el Driver
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://192.168.16.22:3306/BiblioTech?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
            String root = "root";
            String contr = "";

            conexion = DriverManager.getConnection(url, root, contr);

            Log.d("MiConexion", "¡Conectado exitosamente a MySQL en XAMPP!");
        } catch (Exception e) {
            Log.e("MiConexion", "Error de conexión: " + e.getMessage());
        }

    }

    public static ConexionBD getInstancia(){
        if(instancia == null){
            instancia = new ConexionBD();
        }

        return instancia;
    }

    public Connection getConexion(){
        try{
            if (conexion == null || conexion.isClosed()){
                Log.e("MiConexion", "La conexion esta cerrada o nula");
            }
        } catch (SQLException e) {
            Log.e("MiConexion", "Error al verificar el estado de la conexión: " + e.getMessage());

        }

        return  conexion;
    }


}
