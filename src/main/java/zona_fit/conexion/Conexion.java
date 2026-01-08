package zona_fit.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection getConnection(){
        Connection conexion = null;
        String baseDatos = "zona_fit";
        String url = "jdbc:mysql://localhost:3306/"+baseDatos;
        String usuario = "root";
        String password= "admin";
        try{
            conexion = DriverManager.getConnection(url,usuario,password);
        } catch (Exception e) {
            System.out.println("Error al conectarse a la BD: "+e.getMessage());;
        }
        return conexion;
    }

}
