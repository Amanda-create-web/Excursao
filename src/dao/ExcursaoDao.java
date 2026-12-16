
package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ExcursaoDao {
    private static final Logger LOGGER = Logger.getLogger(ExcursaoDao.class.getName());
    public boolean salvar(
        String nome,
        String local,
        java.util.Date dataUtil,
        double valor,
        int vagas,
        String statusChar,
        int idOrganizador,
        int idResponsavel){
        
        String sql = "INSERT INTO excursao (nome,local,data,valor,vagas,status,id_organizador,id_responsavel) VALUES(?,?,?,?,?,?,?,?)";
        Conexao conexao = new Conexao();
        if(!conexao.conectar()|| conexao.conn == null){
            return false;
        }
        
        try(Connection conn = conexao.conn;
                PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1,nome);
            stmt.setString(2,local);
            if(dataUtil != null){
                stmt.setDate(3, new java.sql.Date(dataUtil.getTime()));
            } else{
                stmt.setNull(3, java.sql.Types.DATE);
            }
            stmt.setDouble(4, valor);
            stmt.setInt(5, vagas);
            stmt.setString(6, statusChar);
            stmt.setInt(7, idOrganizador);
            stmt.setInt(8, idResponsavel);
            
            return stmt.executeUpdate()>0;
        } catch(SQLException ex){
            LOGGER.log(Level.SEVERE,"Erro ao salvar a excursão",ex);
          return false;  
        }
    }
    
    public java.util.List<excursao.Excursao> listarAtivas(){
        java.util.List<excursao.Excursao> lista = new java.util.ArrayList<>();
        String sql = "SELECT*FROM excursao WHERE STATUS ='A' OR status = 'Ativa' OR status = '1'";
        
        Conexao conexao = new Conexao();
        if(!conexao.conectar() || conexao.conn == null){
            return lista;
        }
     try(Connection conn = conexao.conn;
         PreparedStatement stmt = conn.prepareStatement(sql);
         java.sql.ResultSet rs = stmt.executeQuery()){
         
         while(rs.next()){
             excursao.Excursao ex = new excursao.Excursao();
             ex.setId(rs.getInt("ID_excursao"));
             ex.setNome(rs.getString("nome"));
             ex.setLocal(rs.getString("local"));
             ex.setDataViagem(rs.getDate("data"));
             ex.setValor(rs.getDouble("valor"));
             ex.setVagas(rs.getInt("vagas"));
             
             String st = rs.getString("status");
             boolean ativa = "A".equalsIgnoreCase(st)||"Ativa".equalsIgnoreCase(st)|| "1".equals(st);
             ex.setStatus(ativa);
             
             lista.add(ex);
         }
     } catch (SQLException ex){
         LOGGER.log(Level.SEVERE,"Erro ao listar excursões ativas",ex);
     }
      return lista;   
    }
}

