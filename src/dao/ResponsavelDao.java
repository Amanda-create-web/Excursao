
package dao;

import excursao.responsavel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ResponsavelDao {
    private static final Logger LOGGER = Logger.getLogger(ResponsavelDao.class.getName());
    
    public responsavel autenticar(String login,String senha){
        String sql = "SELECT*FROM responsavelExcursao WHERE TRIM(login)= ? AND senha=?";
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
                String nomeBanco = rs.getString("nome");
                String loginBanco = rs.getString("login");
                String senhaBanco = rs.getString("senha");
                
                return new responsavel(nomeBanco, loginBanco, senhaBanco){};
            }
        }
        }catch (SQLException ex){
            LOGGER.log(Level.SEVERE,"Erro ao autenticar responsavel no banco",ex);
        }

        return null;
    }  
    
    public java.util.List<excursao.responsavel> listarTodos(){
        java.util.List<excursao.responsavel> lista = new java.util.ArrayList();
        String sql = "SELECT*FROM responsavelExcursao";
        Conexao conexao = new Conexao();
        
        if(!conexao.conectar()|| conexao.conn == null){
            return lista;
        }
        
        try (java.sql.Connection conn = conexao.conn;
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()){
            while (rs.next()){
                excursao.responsavel r = new excursao.responsavel(){};
                r.setId(rs.getInt("ID_responsavel"));
                r.setNome(rs.getString("nome"));
                lista.add(r);
            }
        } catch (java.sql.SQLException ex){
            java.util.logging.Logger.getLogger(ResponsavelDao.class.getName())
            .log(java.util.logging.Level.SEVERE,"Erro ao buscar responsáveis",ex);
            ex.printStackTrace();
        }
        return lista;
    } 
    
}