
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class Conexao {
   
    Connection conn; 

    public String url = "jdbc:mysql://localhost:3306/excursao"; 
    public String user = "root"; 
    public String password = ""; 
    
    
    public boolean conectar(){
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexão realizada com sucesso");
            return true;
        } catch (ClassNotFoundException ex) {
            System.out.println("Driver não encontrado " + ex.getMessage());
            return false;
        } catch (SQLException ex){
            System.out.println("Falha na conexão com  o banco:" + ex.getMessage());
            return false;
        }
    }
    
        
    public void desconectar(){
        try{
            conn.close();
        } catch(SQLException ex){
            
        }
    }
}