
package excursao;


public abstract class responsavel {
    private String nome;
    private String login;
    private String senha;
    private int id;
    public responsavel (String nome, String login, String senha){
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }
    
    public responsavel(){
        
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
       
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    
    public String getLogin(){return login;}
    public void setLogin(String login){ this.login = login;}
    
    public String getSenha(){return senha;}
    public void setSenha(String senha){this.senha = senha;}
}
