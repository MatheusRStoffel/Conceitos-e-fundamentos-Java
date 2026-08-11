public class ContaBancaria {

    int numero;
    double saldo;
    Correntista correntista;

    public void setNumero(int numero){
        this.numero = numero;
    }

    public int getNumero(){
        return numero;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public double getSaldo(){
        return saldo;    
    }

    public void setCorrentitsa (Correntista correntista){
        this.correntista = correntista;
    }

    public Correntista getCorrentista(){
        return correntista;
    }
}
