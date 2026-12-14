package AgendamentoMedico;


public class Consulta {

    private String especialidade;
    private String horario;
    private String cpfPaciente;
    private boolean disponivel;

    public Consulta(String especialidade, String horario) {
        this.especialidade = especialidade;
        this.horario = horario;
        this.disponivel = true;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getCpfPaciente() {
        return cpfPaciente;
    }

    public void setCpfPaciente(String cpfPaciente) {
        this.cpfPaciente = cpfPaciente;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void agendar(String cpf) {
        this.cpfPaciente = cpf;
        this.disponivel = false;
    }
}

