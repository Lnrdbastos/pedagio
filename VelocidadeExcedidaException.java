package Pedágio;

public class VelocidadeExcedidaException extends Exception {
    public VelocidadeExcedidaException(String placa, int velocidade) {
        super("ALERTA: O veículo de placa " + placa + " passou a " + velocidade + "km/h! (Limite: 100km/h)");
    }
}