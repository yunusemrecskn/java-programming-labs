/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author acer
 */
package mesajlasma;

import com.mysql.jdbc.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class db {
   public static Connection mycon() throws ClassNotFoundException{
     
        Connection con = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = (Connection) DriverManager.getConnection("jdbc:mysql//localhost:3306/chat", "root", "YOUR_DB_PASSWORD");
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
        return con;
    }
    
}    
