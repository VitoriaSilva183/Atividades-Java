
public class Lampada {

    private String comodo;
    private boolean estaLigada;

    public String getComodo() {
        return comodo;
    }

    public void setComodo(String comodo) {
        this.comodo = comodo;
    }

    public boolean getEstaLigada() {
        return estaLigada;
    }

    public void setEstaLigada(boolean estaLigada) {
        this.estaLigada = estaLigada;
    }

    public void ligar() {
        estaLigada = true;
    }

    public void desligar() {
        estaLigada = false;
    }

    public void observar() {

        if (estaLigada == true) {
            System.out.println("A lampada da " + comodo + " esta LIGADA.");
        } else {
            System.out.println("A lampada da " + comodo + " esta DESLIGADA.");
        }
    }
}

