package padaria;

public class Pao extends ProdutoPadaria {
    @Override
    public void preparar() {
        System.out.println("Preparando pão fresco.");
    }
}
