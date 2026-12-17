
public class Main {

    public static void main(String[] args) {

        // EXERCICIO 1 - CARRO

        System.out.println("=== CARRO ===");

        Carro carro = new Carro();

        carro.setMarca("Fiat");
        carro.setModelo("Uno");
        carro.setVelocidade(0.0);

        carro.acelerar();
        carro.acelerar();

        carro.exibirDados();


        // EXERCICIO 2 - LAMPADA

        System.out.println("\n=== LAMPADA ===");

        Lampada lampada = new Lampada();

        lampada.setComodo("Cozinha");
        lampada.setEstaLigada(false);

        lampada.observar();

        lampada.ligar();

        lampada.observar();


        // EXERCICIO 3 - CONTA BANCARIA

        System.out.println("\n=== CONTA BANCARIA ===");

        ContaBancaria conta = new ContaBancaria();

        conta.setTitular("Carlos");
        conta.setSaldo(100.0);

        conta.depositar(50.0);
        conta.sacar(30.0);

        conta.consultarSaldo();


        // EXERCICIO 4 - RETANGULO

        System.out.println("\n=== RETANGULO ===");

        Retangulo retangulo = new Retangulo();

        retangulo.setBase(5.0);
        retangulo.setAltura(3.0);

        System.out.println("Area: " + retangulo.calcularArea());
        System.out.println("Perimetro: " + retangulo.calcularPerimetro());


        // EXERCICIO 5 - ALUNO

        System.out.println("\n=== ALUNO ===");

        Aluno aluno = new Aluno();

        aluno.setNome("Vitoria");
        aluno.setNota1(8.0);
        aluno.setNota2(7.0);

        aluno.verificarSituacao();
    }
}

