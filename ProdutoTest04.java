package test;

import dominio.Produto;

// Exercício 21 – Aplicar desconto em produto
public class ProdutoTest04 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Fone de ouvido";
        produto.preco = 100.0;

        System.out.println("Preço original: R$ " + produto.preco);
        System.out.println("Preço com 10% de desconto: R$ " + produto.aplicarDesconto(10)); // 10 é o argumento
    }
}
