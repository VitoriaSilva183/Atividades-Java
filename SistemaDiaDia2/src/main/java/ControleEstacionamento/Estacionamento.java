package ControleEstacionamento;


import java.util.ArrayList;
import java.time.Duration;
import java.time.LocalDateTime;

public class Estacionamento {

    private ArrayList<Veiculo> veiculos = new ArrayList<>();
    private int totalVagas = 5;

    public int getTotalVagas() {
        return totalVagas;
    }

    public void setTotalVagas(int totalVagas) {
        if (totalVagas >= 0) {
            this.totalVagas = totalVagas;
        }
    }

    public boolean verificarVagas() {
        return veiculos.size() < totalVagas;
    }

    public void registrarEntrada(String placa, String tipo) {

        Veiculo novo = new Veiculo(placa, tipo);

        veiculos.add(novo);

        System.out.println("\nEntrada registrada com sucesso.");
        System.out.println("Placa: " + novo.getPlaca());
        System.out.println("Tipo: " + novo.getTipo());
    }

    public Veiculo procurarVeiculo(String placa) {

        for (Veiculo veiculo : veiculos) {

            if (veiculo.getPlaca().equalsIgnoreCase(placa)) {
                return veiculo;
            }
        }

        return null;
    }

    public long calcularHoras(Veiculo veiculo) {

        LocalDateTime saida = LocalDateTime.now();

        long minutos = Duration.between(
                veiculo.getEntrada(), saida
        ).toMinutes();

        return Math.max(1, (minutos + 59) / 60);
    }

    public double calcularValor(long horas) {

        if (horas <= 1) {

            return 10.00;

        } else {

            return 10.00 + ((horas - 1) * 5.00);
        }
    }

    public void liberarSaida(Veiculo veiculo) {

        veiculos.remove(veiculo);

        System.out.println("\nSaída liberada.");
        System.out.println("Veículo removido do estacionamento.");
    }

    public void mostrarVagas() {

        System.out.println("\nVagas ocupadas: " + veiculos.size());

        System.out.println("Vagas disponíveis: "
                + (totalVagas - veiculos.size()));
    }
}

