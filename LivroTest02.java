package test;

import dominio.Livro;

// Exercício 18 – Livro grande ou pequeno
public class LivroTest02 {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Dom Casmurro";
        livro1.numeroPaginas = 256;

        Livro livro2 = new Livro();
        livro2.titulo = "O Senhor dos Anéis";
        livro2.numeroPaginas = 1200;

        System.out.println(livro1.titulo + " (" + livro1.numeroPaginas + " páginas): " + livro1.verificarTamanho());
        System.out.println(livro2.titulo + " (" + livro2.numeroPaginas + " páginas): " + livro2.verificarTamanho());
    }
}
