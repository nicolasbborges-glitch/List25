package restaurante;

public class Main4 {
    public static void main(String[] args) {
        Prato p1 = new Pizza();
        Prato p2 = new Lasanha();
        Prato p3 = new Salada();

        System.out.println(p1.getNome() + " - R$" + p1.calcularPreco());
        System.out.println(p2.getNome() + " - R$" + p2.calcularPreco());
        System.out.println(p3.getNome() + " - R$" + p3.calcularPreco());
    }
}
