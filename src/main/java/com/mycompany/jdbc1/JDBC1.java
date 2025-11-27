package com.mycompany.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JDBC1 {
    public static void main(String[] args) {
        String usuario  = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/lumen_db";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            conexion = DriverManager.getConnection(url, usuario, password);
            statement = conexion.createStatement();
            rs = statement.executeQuery("SELECT * FROM cliente");
            while (rs.next()){ 
                System.out.println(rs.getString("nombre"));
            }
            
            // Inserción de datos
            statement.execute("INSERT INTO `cliente` (`id`, `Nombre`, `Celular`, `Correo`) VALUES ('1556', 'Mario Perez', '32278922', 'vadbkdmk@hotl.com');");
                System.out.println("");
            rs = statement.executeQuery("SELECT * FROM cliente");
            while (rs.next()){ 
                System.out.println(rs.getString("nombre"));
            }
            
            // Actualización de datos
            statement.execute("UPDATE 'cliente' SET 'nombre' = 'Mario Perez Rojas' WHERE 'cliente'.'nombre' = 'Mario Perez';");
                System.out.println("");
            rs = statement.executeQuery("SELECT * FROM cliente");
            while (rs.next()){ 
                System.out.println(rs.getString("nombre"));
            }
            // Eliminación de datos
            statement.execute("DELETE FROM 'cliente' WHERE 'cliente'.'id' = 1556;");
                System.out.println("");
            rs = statement.executeQuery("SELECT * FROM cliente");
            while (rs.next()){ 
                System.out.println(rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(JDBC1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
