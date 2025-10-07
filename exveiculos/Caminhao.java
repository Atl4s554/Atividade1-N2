package exveiculos;

public class Caminhao extends Veiculo {
    /* Classes que sobrescreve a classe calcularPedagio
    da classe Veiculo e aplica um processo diferente para o caminhão
     com base na quantidade de eixos */
    private int numeroDeEixos;

    public Caminhao(int numeroDeEixos) {
        this.numeroDeEixos = numeroDeEixos;
    }

    @Override
    public double calcularPedagio() {
        double taxaBase = 5.50;
        double taxaPorEixo = 2.00;
        return taxaBase + (this.numeroDeEixos * taxaPorEixo);
    }
}