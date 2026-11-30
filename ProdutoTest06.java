package test;

import dominio.Produto;

// Exercício 27 – Calcular frete do produto
public class ProdutoTest06 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Cadeira";
        produto.preco = 450.0;

        double taxaFrete = 35.5;
        System.out.println("Preço do produto: R$ " + produto.preco);
        System.out.println("Frete: R$ " + taxaFrete);
        System.out.println("Valor final: R$ " + produto.calcularFrete(taxaFrete));
    }
}
