package contas;

public class Main3 {
    public static void main(String[] args) {
        Conta c1 = new ContaPoupanca();
        Conta c2 = new ContaInvestimento();

        System.out.println("Rendimento Poupança: " + c1.calcularRendimento());
        System.out.println("Rendimento Investimento: " + c2.calcularRendimento());
    }
}
