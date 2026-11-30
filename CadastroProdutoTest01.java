package test;

import dominio.CadastroProduto;
import dominio.ImpressoraProduto;
import dominio.Produto;

// Exercício 43 – Cadastrar produto
public class CadastroProdutoTest01 {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        CadastroProduto cadastro = new CadastroProduto();
        cadastro.cadastrar(produto1, "Notebook", 3500.0, 10);
        cadastro.cadastrar(produto2, "Mouse", 80.0, 25);

        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto1);
        impressora.imprime(produto2);
    }
}
