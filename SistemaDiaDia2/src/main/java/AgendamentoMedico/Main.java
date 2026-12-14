package AgendamentoMedico;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Agendamento sistema = new Agendamento();

        System.out.println("===== AGENDAMENTO MEDICO =====");

        System.out.print("Informe seu CPF: ");
        String cpf = entrada.nextLine();

        System.out.print("Informe seu nome: ");
        String nome = entrada.nextLine();

        System.out.print("Especialidade desejada: ");
        String especialidade = entrada.nextLine();

        if (!sistema.verificarPaciente(cpf)) {

            System.out.println("\nPaciente não cadastrado.");

        } else {

            if (!sistema.verificarHorarios(especialidade)) {

                System.out.println("\nNão há horários disponíveis.");

            } else {

                sistema.mostrarHorarios(especialidade);

                System.out.print("\nEscolha o número do horário: ");
                int opcao = entrada.nextInt();

                if (sistema.agendarConsulta(opcao, especialidade, cpf)) {

                    System.out.println("\nConsulta agendada com sucesso.");
                    System.out.println("Confirmação enviada!");

                } else {

                    System.out.println("\nHorário indisponível.");
                }
            }
        }

        System.out.println("\nSistema encerrado.");

        entrada.close();
    }
}
