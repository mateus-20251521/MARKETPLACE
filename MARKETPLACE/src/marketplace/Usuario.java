package marketplace;

import java.util.ArrayList;

public class Usuario {
    private String nome;
    private String nusuario;
    private String cpf;
    private String endereco;
    private String email;
    private String telefone;
    private String senha;
    private String produto;
    private int id;
    private boolean vendedor;
    
    public int setId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public boolean setVendedor() {
        return vendedor;
    }
    
    public void setVendedor(boolean vendedor) {
        this.vendedor = vendedor;
    }
    
    public String setNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String setEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public String setEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String setTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    public String setProduto() {
        return produto;
    }
        
    public String setCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String setSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    
    
        
    
    

}
