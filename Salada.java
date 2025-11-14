package restaurante;

public class Salada extends Prato {
    @Override
    public String getNome() { return "Salada"; }

    @Override
    public double calcularPreco() { return 18.0; }
}
