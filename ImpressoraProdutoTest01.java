package test;

import dominio.ImpressoraProduto;
import dominio.Produto;

// Exercício 33 – Imprimir dados do produto
public class ImpressoraProdutoTest01 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Notebook";
        produto1.preco = 3500.0;
        produto1.quantidade = 10;

        Produto produto2 = new Produto();
        produto2.nome = "Mouse";
        produto2.preco = 80.0;
        produto2.quantidade = 25;

        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto1);
        impressora.imprime(produto2);
    }
}
