package Pedágio;

import java.util.ArrayList;
import java.util.List;

public class SistemaPedagio {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA ECOTOLL INICIADO ===\n");

        List<Veiculo> filaPedagio = new ArrayList<>();
        double totalArrecadado = 0;

        // 1. Tentar criar veículos e adicionar na fila
        // Usamos try/catch para capturar quem passar correndo
        try {
            // Carro comum (ok)
            filaPedagio.add(new Carro("ABC-1234", "Fiat Uno", 80));
            
            // Caminhão com 3 eixos (ok)
            filaPedagio.add(new Caminhao("XYZ-9876", "Volvo FH", 90, 3));
            
            // Viatura da Polícia (ok - isento)
            filaPedagio.add(new Viatura("POL-1900", "Blazer", 95, "Polícia"));

            // Carro apressadinho (Vai gerar exceção e não entra na fila de cobrança normal)
            // Se descomentar a linha abaixo, o programa avisa o erro mas continua a execução
            // filaPedagio.add(new Carro("RUN-5000", "Ferrari", 180)); 

        } catch (VelocidadeExcedidaException e) {
            System.out.println("!!! RADAR ACIONADO !!!");
            System.out.println(e.getMessage());
            System.out.println("-------------------------------------------------");
        }

        // 2. Processar a fila (Logica Principal)
        System.out.println(">>> Processando fila de veículos...");
        
        for (Veiculo v : filaPedagio) {
            v.exibirInformacoes();

            // VERIFICAÇÃO CHAVE: O veículo é pagável?
            if (v instanceof Pagavel) {
                // Faz o cast (conversão) seguro para a interface
                Pagavel veiculoPagante = (Pagavel) v;
                double valor = veiculoPagante.calcularTarifa();
                
                totalArrecadado += valor;
                System.out.printf("   Status: Cobrança Realizada. Valor: R$ %.2f%n", valor);
            } else {
                // Se não implementa Pagavel (caso da Viatura)
                System.out.println("   Status: ISENTO DE TARIFA.");
            }
            System.out.println("-------------------------------------------------");
        }

        System.out.printf("TOTAL ARRECADADO NO CAIXA: R$ %.2f%n", totalArrecadado);
    }
}