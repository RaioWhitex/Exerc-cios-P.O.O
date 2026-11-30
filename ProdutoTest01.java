package test;

import dominio.Produto;

// Exercício 4 – Classe Produto
public class ProdutoTest01 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Notebook";
        produto.preco = 3500.0;
        produto.quantidade = 10;

        System.out.println("Nome: " + produto.nome);
        System.out.println("Preço: R$ " + produto.preco);
        System.out.println("Quantidade: " + produto.quantidade);
    }
}
