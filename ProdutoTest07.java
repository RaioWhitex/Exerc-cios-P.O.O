package test;

import dominio.Produto;

// Exercício 30 – Verificar estoque mínimo
public class ProdutoTest07 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Caneta";
        produto.quantidade = 3;

        int quantidadeMinima = 5;
        System.out.println(produto.nome + ": " + produto.quantidade + " unidades em estoque");
        System.out.println("Estoque abaixo de " + quantidadeMinima + " unidades? " + produto.estoqueBaixo(quantidadeMinima));
    }
}
