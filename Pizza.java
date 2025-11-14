package restaurante;

public class Pizza extends Prato {
    @Override
    public String getNome() { return "Pizza"; }

    @Override
    public double calcularPreco() { return 40.0; }
}
