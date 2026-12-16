
package dao;

import excursao.organizador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;



public class OrganizadorDao {
    private static final Logger LOGGER = Logger.getLogger(OrganizadorDao.class.getName());
    
    public organizador autenticar(String login,String senha){
        String sql = "SELECT*FROM organizadorExcursao WHERE TRIM(login)= ? AND senha=?";
        Conexao conexao = new Conexao();
        
        if(!conexao.conectar()|| conexao.conn == null){
            return null;
        }
        
        try(Connection conn = conexao.conn;
                PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, login);
            stmt.setString(2, senha);
            
        try(ResultSet rs = stmt.executeQuery()){
            if(rs.next()){
                int idBanco = rs.getInt("id_organizador");
                String nomeBanco = rs.getString("nome");
                String loginBanco = rs.getString("login");
                String senhaBanco = rs.getString("senha");
                
                
               excursao.organizador org = new excursao.organizador(nomeBanco,loginBanco ,senhaBanco );
               org.setId(idBanco);
               return org;
               
            }
        } 
        } catch (SQLException ex){
            LOGGER.log(Level.SEVERE,"Erro ao autenticar organizador no banco",ex);
        }
        return null;
    }
}
