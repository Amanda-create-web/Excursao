
package excursao;

import java.util.ArrayList;
import java.util.List;


public class organizador extends responsavel {
    private List<Excursao> viagens;
    
    public organizador(String nome, String login, String senha){
        super(nome,login,senha);
        this.viagens = new ArrayList<>();
    }
    
    public List<Excursao> getViagens(){return viagens;}
    public void addViagem (Excursao viagem){this.viagens.add(viagem);}
    
}


