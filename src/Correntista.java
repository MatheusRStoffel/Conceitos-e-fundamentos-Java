public class Correntista {

    String nome;
    String cpf;
    ContaBancaria contaBancaria;

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return nome;
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public String getCpf(){
        return cpf;
    }

    public void setContaBancaria (ContaBancaria contaBancaria){
        this.contaBancaria = contaBancaria;
    }

    public ContaBancaria getContaBancaria(){
        return contaBancaria;
    }
    
}
