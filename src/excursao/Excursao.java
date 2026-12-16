
package excursao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Excursao {
    private int id;
    private String nome;
    private String local;
    private Date dataViagem;
    private double valor;
    private int vagas;
    private boolean status;
    private List<passageiro> passageiros;
    private List<pagamento> pagamentos;
    public static organizador orgLogado;
    
    // CONSTRUTOR 
    public Excursao(String nome, String local, Date dataViagem, double valor, int vagas, boolean status) {
        this.nome = nome;
        this.local = local;
        this.dataViagem = dataViagem;
        this.valor = valor;
        this.vagas = vagas;
        this.status = status;
        this.passageiros = new ArrayList<>();
        this.pagamentos = new ArrayList<>();
    }
    
    //MÉTODOS
   public void inativarViagem(){ 
    this.status = false;
   }
   
   public Excursao (){
       
   }
   
   public int getId(){
       return id;
   }
   public void setId(int id){
       this.id = id;
   }
   
   public String toString(){
       return this.nome;
   }
//GET AND SET

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Date getDataViagem() {
        return dataViagem;
    }

    public void setDataViagem(Date dataViagem) {
        this.dataViagem = dataViagem;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getVagas() {
        return vagas;
    }

    public void setVagas(int vagas) {
        this.vagas = vagas;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public List<passageiro> getPassageiros() {
        return passageiros;
    }

    public void setPassageiros(List<passageiro> passageiros) {
        this.passageiros = passageiros;
    }

    public List<pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }




}
