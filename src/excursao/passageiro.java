
package excursao;

import java.util.ArrayList;
import java.util.List;


public class passageiro {
    private String nome;
    private String cpf;
    private String telefone;
    private List<pagamento> pagamentos;
    
      private String excursao;
      
      
     
    
    public String getExcursao(){
        return excursao !=null? excursao : "Não imformada";
        
    }
    public void setExcursao(String excursao){
        this.excursao= excursao;
    }
    public static List<passageiro> listaPassageiros = new ArrayList<>();
    
    public passageiro(String nome, String cpf, String telefone,String excursao){
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.excursao= excursao;
        this.pagamentos = new ArrayList<>();
    }
    
    //MÉTODOS
    public void inscreverPassageiro(pagamento passageiro){
        pagamentos.add(passageiro);
    }
    public void removerPassageiro(int index){
            pagamentos.remove(index);
    }

    
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }

    
            
            
            
            
            
            
            
            
            
            
}
