
package dao;

import java.sql.Connection;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class PassageiroDao {
    
    private static final Logger LOGGER = Logger.getLogger(PassageiroDao.class.getName());
    public boolean salvar (excursao.passageiro p){
        String sql = "INSERT INTO passageiros (nome, cpf, telefone) VALUES (?,?,?)";
        
        Conexao conexao = new Conexao();
        
        if(!conexao.conectar()|| conexao.conn == null){
            return false;
        }
    
            try(Connection conn = conexao.conn;
                    PreparedStatement stmt= conn.prepareStatement(sql)){
                
                stmt.setString(1, p.getNome());
                stmt.setString(2, p.getCpf());
                stmt.setString(3, p.getTelefone());
                
                return stmt.executeUpdate() > 0;
                
                
            } catch (SQLException ex){
               LOGGER.log(Level.SEVERE,"Erro ao salvar passageiro no banco",ex);
               return false;
            }
    }

    
    public List <excursao.passageiro> listarTodos(){
        List<excursao.passageiro> lista = new ArrayList<> ();
        String sql= "SELECT * FROM passageiros";
        Conexao conexao = new Conexao();
        
        if(!conexao.conectar() || conexao.conn == null){
            return lista;
        }
            try
                (PreparedStatement stmt = conexao.conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()){
                
                while(rs.next()){
                    excursao.passageiro p = new excursao.passageiro(
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("telefone"),
                            ""
                    );
                    lista.add(p);
                    
                }
              
            } catch (SQLException ex){
               LOGGER.log(Level.SEVERE,"Erro ao listar passageiros no banco",ex);
            }
        
        return lista;
    }
    
    public boolean cpfJaCadastrado(String cpf){
        String  cpfNumeros = (cpf == null)?"": cpf.replaceAll("[^0-9]", "");
        if(cpfNumeros.length()!=11){
            return false;
        }
        String sql = "SELECT cpf FROM passageiros";
                
        
        Conexao conexao = new Conexao();
         if(!conexao.conectar() || conexao.conn == null){
            return false;
       
         }    
          
         try( java.sql.PreparedStatement stmt = conexao.conn.prepareStatement(sql);
              java.sql.ResultSet rs = stmt.executeQuery()){
          while(rs.next()){
              String cpfBanco = rs.getString("cpf");
              if(cpfBanco != null && cpfNumeros.equals(cpfBanco.replaceAll("[^0-9]",""))){
              return true;
          }
          }
         
        } catch(java.sql.SQLException e){
            System.out.println("Erro ao consultar CPF"+ e.getMessage());
            
        }
            return false;
    }
    
    public boolean salvarComExcursao(
       excursao.passageiro p,
       int idExcursao,
       
       String formaPagamento,
       boolean pago
    ){
      String sqlPassageiro = "INSERT INTO passageiros (nome,cpf,telefone) VALUES (?,?,?)";
      String sqlPagamento = "INSERT INTO pagamento ( formaPagamento, passageiroPago,ID_excursao, ID_passageiro) VALUES (?,?,?,?)";
      
      Conexao conexao = new Conexao();
      if(!conexao.conectar()|| conexao.conn == null){
          return false;
      }
      
      try(java.sql.Connection conn= conexao.conn;
          java.sql.PreparedStatement stmtPass = conn.prepareStatement(sqlPassageiro,java.sql.Statement.RETURN_GENERATED_KEYS)){
          
          stmtPass.setString(1,p.getNome());
          stmtPass.setString(2, p.getCpf());
          stmtPass.setString(3, p.getTelefone());
          
         if(stmtPass.executeUpdate() <=0){
             return false;
         }
         int idPassageiro = 0 ;
         try(java.sql.ResultSet rsKeys = stmtPass.getGeneratedKeys()){
            if(rsKeys.next()){
                idPassageiro = rsKeys.getInt(1);
            } 
         }
         if (idPassageiro <= 0){
             return false;
         }
         String pagoTexto = pago ? "sim":"não";
         try(java.sql.PreparedStatement stmtPag = conn.prepareStatement(sqlPagamento)){
             stmtPag.setString(1, formaPagamento);
             stmtPag.setString(2, pagoTexto);
             stmtPag.setInt(3,idExcursao);
             stmtPag.setInt(4, idPassageiro);
             return stmtPag.executeUpdate() > 0;
         }
      } catch(java.sql.SQLException ex){
          LOGGER.log(java.util.logging.Level.SEVERE,"Erro ao salvar o passageiro e pagamento", ex);
          return false;
      }
    }

    public java.util.List<excursao.Planilha> listarPlanilhaPagamentos(){
        java.util.List<excursao.Planilha> lista = new java.util.ArrayList<>();
        String sql = "SELECT pg.ID_pagamento, pa.ID_passageiro, pa.nome, pa.cpf," + " pg.passageiroPago, pg.formaPagamento, ex.nome AS nomeExcursao " + " FROM pagamento pg" + " INNER JOIN passageiros pa ON pg.ID_passageiro = pa.ID_passageiro" + " INNER JOIN excursao ex ON pg.ID_excursao = ex.ID_excursao";
        
        Conexao conexao = new Conexao();
        if(!conexao.conectar()|| conexao.conn == null){
            return lista;
        }
        
        try(java.sql.Connection conn = conexao.conn;
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery() ){
            
            while (rs.next()){
                int idPagamento = rs.getInt("ID_pagamento");
                int idPassageiro = rs.getInt("ID_passageiro");
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");
                
                String pagoRaw = rs.getString("passageiroPago");
                String pago = (pagoRaw != null && (pagoRaw.equalsIgnoreCase("sim")||pagoRaw.equalsIgnoreCase("s")|| pagoRaw.equalsIgnoreCase("1")))
                    ?"Sim"
                    :"Não";
                
                String forma = rs.getString("formaPagamento");
                if(forma == null){
                    forma ="";
                }
                String nomeExcursao = rs.getString("nomeExcursao");
                lista.add(new excursao.Planilha(idPagamento,idPassageiro,nome,cpf,pago,forma,nomeExcursao));
               
            }
        } catch (java.sql.SQLException ex){
            System.err.println("Erro ao listar a planilha de pagamento" + ex.getMessage());
        }
        return lista;
    }
    
     public boolean excluirPagamentoPorId(int idPagamento){
         String sql = "DELETE FROM pagamento WHERE ID_pagamento = ? ";
         
         Conexao conexao = new Conexao();
         if(!conexao.conectar()|| conexao.conn == null){
            return false;
        }
        
        try(java.sql.Connection conn = conexao.conn;
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setInt(1, idPagamento);
            return stmt.executeUpdate()> 0;
            
        } catch (java.sql.SQLException ex){
            System.err.println("Erro ao excluir o pagamento" + ex.getMessage());
        }
        return false;
     }
     
     public boolean atualizarPagamentoPorId(int idPagamento, String formaPagamento, String passageiroPago){
         String sql = " UPDATE pagamento SET formaPagamento = ? , passageiroPago = ? WHERE ID_pagamento = ? ";
         
         Conexao conexao = new Conexao();
         if(!conexao.conectar()|| conexao.conn == null){
            return false;
        }
         
         try(java.sql.Connection conn = conexao.conn;
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql)){
             
             stmt.setString(1, formaPagamento);
             stmt.setString(2, passageiroPago);
             stmt.setInt(3, idPagamento);
             return stmt.executeUpdate() > 0;
             
         } catch (java.sql.SQLException ex){
             System.err.println("Erro ao atualizar pagamento" + ex.getMessage());
             return false;
         }
     }
     
     public boolean atualizarPassageiroPorId(int idPassageiro, String nome, String cpf){
         String sql = "UPDATE passageiros SET nome = ?, cpf = ? WHERE ID_passageiro = ?";
         
         Conexao conexao = new Conexao();
         if(!conexao.conectar()|| conexao.conn == null){
            return false;
         } 
         try(java.sql.Connection conn = conexao.conn;
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql)){
             
             stmt.setString(1, nome);
             stmt.setString(2, cpf);
             stmt.setInt(3, idPassageiro);
             return stmt.executeUpdate() > 0;
         } catch (java.sql.SQLException ex){
             System.err.println("Erro ao atualizar passageiro" + ex.getMessage());
             return false;
         }   
        
     }
     
     public java.util.List<String> listarNomesExcursoes (){
         java.util.List<String> lista = new java.util.ArrayList<>();
         String sql = "SELECT nome FROM excursao ORDER BY nome";
         
         Conexao conexao = new Conexao();
         if(!conexao.conectar()|| conexao.conn == null){
            return lista;
         } 
        
         try(java.sql.Connection conn = conexao.conn;
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery() ){
             
             while (rs.next()){
                 String nomeExcursao = rs.getString("nome");
                 if(nomeExcursao != null && !nomeExcursao.trim().isEmpty()){
                     lista.add(nomeExcursao);
                 }
             }
         } catch (java.sql.SQLException ex){
             System.err.println("Erro ao listar excursões: " + ex.getMessage());
         }
         return lista;
     }
     
     public boolean atualizarExcursaoPagamentoPorId(int idPagamento, String nomeExcursao){
         String sql = "UPDATE pagamento pg " + " INNER JOIN excursao ex ON ex.nome = ? " + " SET pg.ID_excursao = ex.ID_excursao " + " WHERE pg.ID_pagamento = ? ";
         
        Conexao conexao = new Conexao();
         if(!conexao.conectar()|| conexao.conn == null){
            return false;
         } 
        
        try (java.sql.Connection conn = conexao.conn;
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setString(1,nomeExcursao);
            stmt.setInt(2, idPagamento);
            return stmt.executeUpdate() > 0;
        } catch(java.sql.SQLException ex){
            System.err.println("Erro ao atualizar excursão do pagamento:  " + ex.getMessage());
            return false;
        }
         
     }
}

