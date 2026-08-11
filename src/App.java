public class App {
    public static void main(String[] args) throws Exception {

        Correntista correntista = new Correntista();
        ContaBancaria conta = new ContaBancaria();

        correntista.setNome("João");
        correntista.setCpf("12345678900");

        conta.setNumero(12345);
        conta.setSaldo(1000.00);

        System.out.println("Correntista: " + correntista.getNome());
        System.out.println("Conta: " + conta.getNumero());
        System.out.println("Saldo: " + conta.getSaldo());
    }
}
