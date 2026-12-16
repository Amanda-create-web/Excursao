
package excursao;

import java.util.Date;
import java.util.List;


public class pagamento {
    private Date dataLimite;
    private String formaPagamento;
    private Boolean passageiroPago;
    
    public pagamento(Date dataLimite, String formaPagamento, Boolean passageiroPago){
        this.dataLimite = dataLimite;
        this.formaPagamento = formaPagamento;
        this.passageiroPago = passageiroPago;
    }
    
    
    
  // GET AND SET
    
  
    public Date getDataLimite() {
        return dataLimite;
    }

    public void setDataLimite(Date dataLimite) {
        this.dataLimite = dataLimite;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public Boolean getPassageiroPago() {
        return passageiroPago;
    }

    public void setPassageiroPago(Boolean passageiroPago) {
        this.passageiroPago = passageiroPago;
    }

    
    
}

