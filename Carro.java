package dominio;

// Exercícios 3, 16, 23, 24, 35, 38, 39 e 50
public class Carro {
    public String nome;
    public String modelo;
    public int ano;
    public double velocidadeAtual; // adicionado no exercício 23

    // Exercício 16
    public String verificarIdadeDoCarro() {
        if (this.ano < 2010) {
            return "Carro antigo";
        } else {
            return "Carro novo";
        }
    }

    // Exercício 23
    public boolean isMultado(int limiteDaVia) {
        return this.velocidadeAtual > limiteDaVia;
    }

    // Exercício 24 (reaproveita o isMultado)
    public String gerarMensagemMulta(int limiteDaVia) {
        if (isMultado(limiteDaVia)) {
            return "Passou do limite da via";
        } else {
            return "Não passou do limite da via";
        }
    }

    // Exercício 35
    public void imprimirMulta(int limiteDaVia) {
        if (isMultado(limiteDaVia)) {
            System.out.println("Você tem uma multa para pagar");
        } else {
            System.out.println("Zero multas");
        }
    }

    // Exercício 38
    public void acelerar(double valor) {
        this.velocidadeAtual += valor;
    }

    // Exercício 39
    public void frear(double valor) {
        this.velocidadeAtual -= valor;
        if (this.velocidadeAtual < 0) { // a velocidade não pode ficar negativa
            this.velocidadeAtual = 0;
        }
    }
}
