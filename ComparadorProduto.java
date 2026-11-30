package dominio;

// Exercício 45
public class ComparadorProduto {
    // Em caso de empate, retorna o produto1
    public Produto retornarProdutoMaisCaro(Produto produto1, Produto produto2) {
        if (produto1.preco >= produto2.preco) {
            return produto1;
        } else {
            return produto2;
        }
    }
}
