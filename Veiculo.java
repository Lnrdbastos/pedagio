package Pedágio;

public abstract class Veiculo {
    protected String placa;
    protected String modelo;
    protected int velocidade;

    public Veiculo(String placa, String modelo, int velocidade) throws VelocidadeExcedidaException {
        if (velocidade > 100) {
            throw new VelocidadeExcedidaException(placa, velocidade);
        }
        this.placa = placa;
        this.modelo = modelo;
        this.velocidade = velocidade;
    }

    public void exibirInformacoes() {
        System.out.println("Veículo: " + modelo + " | Placa: " + placa);
    }
}