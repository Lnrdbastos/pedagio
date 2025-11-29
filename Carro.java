package Pedágio;

public class Carro extends Veiculo implements Pagavel {

    public Carro(String placa, String modelo, int velocidade) throws VelocidadeExcedidaException {
        super(placa, modelo, velocidade);
    }

    @Override
    public double calcularTarifa() {
        return 7.00; // Tarifa fixa
    }
}