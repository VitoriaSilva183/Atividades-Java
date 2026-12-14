package ControleEstacionamento;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Estacionamento estacionamento = new Estacionamento();

        int opcao = 0;

        while (opcao != 3) {

            System.out.println("\n===== ESTACIONAMENTO =====");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saída");
            System.out.println("3 - Encerrar sistema");

            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao == 1) {

                System.out.print("\nInforme a placa: ");
                String placa = entrada.nextLine();

                System.out.print("Tipo de veículo (Carro/Moto): ");
                String tipo = entrada.nextLine();

                if (!tipo.equalsIgnoreCase("Carro")
                        && !tipo.equalsIgnoreCase("Moto")) {

                    System.out.println("Tipo de veículo inválido.");

                } else if (estacionamento.procurarVeiculo(placa) != null) {

                    System.out.println("Veículo já está estacionado.");

                } else if (!estacionamento.verificarVagas()) {

                    System.out.println("\nEstacionamento lotado.");

                } else {

                    estacionamento.registrarEntrada(placa, tipo);
                }

            } else if (opcao == 2) {

                System.out.print("\nInforme a placa: ");
                String placa = entrada.nextLine();

                Veiculo veiculo = estacionamento.procurarVeiculo(placa);

                if (veiculo == null) {

                    System.out.println("Veículo não encontrado.");

                } else {

                    long horas = estacionamento.calcularHoras(veiculo);

                    double valor = estacionamento.calcularValor(horas);

                    System.out.println("\n===== RESUMO =====");
                    System.out.println("Placa: " + veiculo.getPlaca());
                    System.out.println("Tipo: " + veiculo.getTipo());
                    System.out.println("Tempo: " + horas + " hora(s)");

                    System.out.printf("Valor: R$ %.2f%n", valor);

                    System.out.println("\nForma de pagamento:");
                    System.out.println("1 - Dinheiro");
                    System.out.println("2 - Cartão");
                    System.out.println("3 - PIX");

                    System.out.print("Escolha: ");
                    int pagamento = entrada.nextInt();
                    entrada.nextLine();

                    if (pagamento >= 1 && pagamento <= 3) {

                        System.out.print("Pagamento aprovado? (S/N): ");

                        String aprovado = entrada.nextLine();

                        if (aprovado.equalsIgnoreCase("S")) {

                            estacionamento.liberarSaida(veiculo);

                        } else {

                            System.out.println("\nPagamento não autorizado.");
                        }

                    } else {

                        System.out.println("Forma de pagamento inválida.");
                    }
                }

            } else if (opcao == 3) {

                System.out.println("\nSistema encerrado.");

            } else {

                System.out.println("\nOpção inválida.");
            }

            if (opcao != 3) {
                estacionamento.mostrarVagas();
            }
        }

        entrada.close();
    }
}
