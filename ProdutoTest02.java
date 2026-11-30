package test;

import dominio.Produto;

// Exercício 14 – Produto com valor total
public class ProdutoTest02 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Notebook";
        produto.preco = 3500.0;
        produto.quantidade = 10;

        System.out.println("Produto: " + produto.nome);
        System.out.println("Preço: R$ " + produto.preco);
        System.out.println("Quantidade: " + produto.quantidade);
        System.out.println("Valor total em estoque: R$ " + produto.calcularValorTotal());
    }
}
