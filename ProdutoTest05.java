package test;

import dominio.Produto;

// Exercício 22 – Aumentar preço do produto
public class ProdutoTest05 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Teclado";
        produto.preco = 150.0;

        System.out.println("Preço atual: R$ " + produto.preco);
        System.out.println("Preço com 20% de aumento: R$ " + produto.aumentarPreco(20));
    }
}
