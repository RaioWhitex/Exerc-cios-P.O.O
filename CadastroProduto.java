package dominio;

// Exercício 43
public class CadastroProduto {
    public void cadastrar(Produto produto, String nome, double preco, int quantidade) {
        produto.nome = nome;
        produto.preco = preco;
        produto.quantidade = quantidade;
    }
}
