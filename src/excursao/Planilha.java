
package excursao;


public class Planilha {
    private int idPagamento;
    private int idPassageiro;
    private String nome;
    private String cpf;
    private String pago;
    private String formaPagamento;
    private String nomeExcursao;

    public Planilha(int idPagamento,int idPassageiro,String nome, String cpf, String pago, String formaPagamento, String nomeExcursao) {
        this.idPagamento = idPagamento;
        this.idPassageiro = idPassageiro;
        this.nome = nome;
        this.cpf = cpf;
        this.pago = pago;
        this.formaPagamento = formaPagamento;
        this.nomeExcursao = nomeExcursao;
    }
    
    public int getIdPagamento(){
        return idPagamento;
    }
    
    public int getIdPassageiro(){
        return idPassageiro;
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

    public String getPago() {
        return pago;
    }

    public void setPago(String pago) {
        this.pago = pago;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getNomeExcursao() {
        return nomeExcursao;
    }

    public void setNomeExcursao(String nomeExcursao) {
        this.nomeExcursao = nomeExcursao;
    }
    
    
}
