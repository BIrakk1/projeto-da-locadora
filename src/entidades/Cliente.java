package entidades;

public class Cliente {
    private int id;
    private String cpf;
    private String nome;

    public Cliente(int id, String cpf, String nome){
        this.id = id;
        this.cpf = cpf;
        this.nome = nome;
    }

    public int getId(){

        return id;
    }
    public String getCpf(){
        return cpf;
    }
    public String getNome(){
        return nome;
    }

    @Override
    public String toString(){
        return "ID: " + id + " | Nome: " + nome + " | CPF: " + cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
