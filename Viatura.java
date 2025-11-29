package Pedágio;

public class Viatura extends Veiculo {
    private String tipo; // Ex: Polícia, Bombeiro

    public Viatura(String placa, String modelo, int velocidade, String tipo) throws VelocidadeExcedidaException {
        super(placa, modelo, velocidade);
        this.tipo = tipo;
    }

    // Sobrescreve para mostrar o tipo da viatura
    @Override
    public void exibirInformacoes() {
        System.out.println("VIATURA OFICIAL (" + tipo + ") - " + modelo + " | Placa: " + placa);
    }
}