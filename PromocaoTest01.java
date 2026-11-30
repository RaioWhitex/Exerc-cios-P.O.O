package test;

import dominio.Produto;
import dominio.Promocao;

// Exercício 48 – Alterar preço de produto por referência
public class PromocaoTest01 {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Smart TV";
        produto.preco = 2000.0;

        System.out.println("Preço antes: R$ " + produto.preco);

        Promocao promocao = new Promocao();
        promocao.aplicarDesconto(produto, 15);

        System.out.println("Preço depois de 15% de desconto: R$ " + produto.preco);
    }
}
