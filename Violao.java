package instrumentos;

public class Violao extends Instrumento {
    @Override
    public void tocar() {
        System.out.println("Violão tocando acordes suaves.");
    }
}
