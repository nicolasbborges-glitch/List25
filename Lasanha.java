package restaurante;

public class Lasanha extends Prato {
    @Override
    public String getNome() { return "Lasanha"; }

    @Override
    public double calcularPreco() { return 32.0; }
}
