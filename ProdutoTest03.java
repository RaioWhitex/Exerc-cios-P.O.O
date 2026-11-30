package test;

import dominio.Produto;

// Exercício 15 – Produto caro ou barato
public class ProdutoTest03 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Notebook";
        produto1.preco = 3500.0;

        Produto produto2 = new Produto();
        produto2.nome = "Mouse";
        produto2.preco = 80.0;

        System.out.println(produto1.nome + " (R$ " + produto1.preco + "): " + produto1.verificarCategoria());
        System.out.println(produto2.nome + " (R$ " + produto2.preco + "): " + produto2.verificarCategoria());
    }
}
