package exveiculos;

public class Carro extends Veiculo {
    /* Classes que sobrescreve a classe calcularPedagio
    da classe Veiculo */
    @Override
    public double calcularPedagio() {
        return 5.50;
    }
}