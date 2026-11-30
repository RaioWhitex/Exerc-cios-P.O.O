package dominio;

// Exercícios 5 e 18
public class Livro {
    public String titulo;
    public String autor;
    public int numeroPaginas;
    public double preco;

    // Exercício 18
    public String verificarTamanho() {
        if (this.numeroPaginas > 300) {
            return "Livro grande";
        } else {
            return "Livro pequeno";
        }
    }
}
