public class Main {

    public static void main(String[] args) {
        
        Conta cc = new ContaCorrente();
        Conta cp = new ContaPoupanca();

        cc.depositar(180);
        
        cc.transferir(30, cp);

        cc.imprimirExtrato();
        System.out.println();
        cp.imprimirExtrato();
    }
}