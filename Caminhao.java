package Pedágio;

public class Caminhao extends Veiculo implements Pagavel {
    private int numeroEixos;

    public Caminhao(String placa, String modelo, int velocidade, int numeroEixos) throws VelocidadeExcedidaException {
        super(placa, modelo, velocidade);
        this.numeroEixos = numeroEixos;
    }

    @Override
    public double calcularTarifa() {
        return 7.00 * numeroEixos; // Tarifa por eixo
    }
}