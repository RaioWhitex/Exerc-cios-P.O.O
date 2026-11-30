package dominio;

// Exercício 48
public class Promocao {
    // Diferente do exercício 21, aqui o preço do produto é ALTERADO
    public void aplicarDesconto(Produto produto, double porcentagem) {
        produto.preco = produto.aplicarDesconto(porcentagem); // reaproveita o método do exercício 21
    }
}
