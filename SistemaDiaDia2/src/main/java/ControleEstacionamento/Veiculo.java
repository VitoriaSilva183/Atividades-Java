package ControleEstacionamento;


import java.time.LocalDateTime;

public class Veiculo {

    private String placa;
    private String tipo;
    private LocalDateTime entrada;

    public Veiculo(String placa, String tipo) {
        this.placa = placa;
        this.tipo = tipo;
        this.entrada = LocalDateTime.now();
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public void setEntrada(LocalDateTime entrada) {
        this.entrada = entrada;
    }
}

