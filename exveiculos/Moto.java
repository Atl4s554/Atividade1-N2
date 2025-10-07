package exveiculos;

public class Moto extends Veiculo {
    /* Classes que sobrescreve a classe calcularPedagio
    da classe Veiculo */
    @Override
    public double calcularPedagio() {
        return 2.75;
    }
}