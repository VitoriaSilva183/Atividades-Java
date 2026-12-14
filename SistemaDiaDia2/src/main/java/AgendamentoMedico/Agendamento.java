package AgendamentoMedico;


import java.util.ArrayList;

public class Agendamento {

    private ArrayList<Paciente> pacientes = new ArrayList<>();
    private ArrayList<Consulta> consultas = new ArrayList<>();

    public Agendamento() {

        pacientes.add(new Paciente("123", "Maria"));
        pacientes.add(new Paciente("456", "Joao"));
        pacientes.add(new Paciente("789", "Ana"));

        consultas.add(new Consulta("Cardiologia", "08:00"));
        consultas.add(new Consulta("Cardiologia", "09:00"));
        consultas.add(new Consulta("Cardiologia", "10:00"));

        consultas.add(new Consulta("Dermatologia", "13:00"));
        consultas.add(new Consulta("Dermatologia", "14:00"));

        consultas.add(new Consulta("Ortopedia", "15:00"));
        consultas.add(new Consulta("Ortopedia", "16:00"));
    }

    public boolean verificarPaciente(String cpf) {

        for (Paciente paciente : pacientes) {

            if (paciente.getCpf().equals(cpf)) {
                return true;
            }
        }

        return false;
    }

    public void mostrarHorarios(String especialidade) {

        System.out.println("\nHorários disponíveis:");

        for (int i = 0; i < consultas.size(); i++) {

            Consulta consulta = consultas.get(i);

            if (consulta.getEspecialidade().equalsIgnoreCase(especialidade)
                    && consulta.isDisponivel()) {

                System.out.println((i + 1) + " - "
                        + consulta.getHorario());
            }
        }
    }

    public boolean verificarHorarios(String especialidade) {

        for (Consulta consulta : consultas) {

            if (consulta.getEspecialidade().equalsIgnoreCase(especialidade)
                    && consulta.isDisponivel()) {

                return true;
            }
        }

        return false;
    }

    public boolean agendarConsulta(int opcao, String especialidade, String cpf) {

        if (opcao < 1 || opcao > consultas.size()) {
            return false;
        }

        Consulta consulta = consultas.get(opcao - 1);

        if (consulta.getEspecialidade().equalsIgnoreCase(especialidade)
                && consulta.isDisponivel()) {

            consulta.agendar(cpf);

            return true;
        }

        return false;
    }
}
