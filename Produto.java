package dominio;

// Exercícios 4, 14, 15, 21, 22, 27 e 30
public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    // Exercício 14
    public double calcularValorTotal() {
        return this.preco * this.quantidade;
    }

    // Exercício 15
    public String verificarCategoria() {
        if (this.preco >= 1000) {
            return "Produto caro";
        } else {
            return "Produto barato";
        }
    }

    // Exercício 21 – só calcula e retorna; o atributo preco continua igual
    public double aplicarDesconto(double porcentagem) {
        return this.preco - (this.preco * porcentagem / 100);
    }

    // Exercício 22 – só calcula e retorna; o atributo preco continua igual
    public double aumentarPreco(double porcentagem) {
        return this.preco + (this.preco * porcentagem / 100);
    }

    // Exercício 27
    public double calcularFrete(double taxaFrete) {
        return this.preco + taxaFrete;
    }

    // Exercício 30
    public boolean estoqueBaixo(int quantidadeMinima) {
        return this.quantidade < quantidadeMinima;
    }
}
