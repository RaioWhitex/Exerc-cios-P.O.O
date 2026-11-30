package test;

import dominio.Livro;

// Exercício 5 – Classe Livro
public class LivroTest01 {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Dom Casmurro";
        livro1.autor = "Machado de Assis";
        livro1.numeroPaginas = 256;
        livro1.preco = 39.9;

        Livro livro2 = new Livro();
        livro2.titulo = "O Senhor dos Anéis";
        livro2.autor = "J. R. R. Tolkien";
        livro2.numeroPaginas = 1200;
        livro2.preco = 149.9;

        System.out.println("Livro 1");
        System.out.println("Título: " + livro1.titulo);
        System.out.println("Autor: " + livro1.autor);
        System.out.println("Páginas: " + livro1.numeroPaginas);
        System.out.println("Preço: R$ " + livro1.preco);

        System.out.println("\nLivro 2");
        System.out.println("Título: " + livro2.titulo);
        System.out.println("Autor: " + livro2.autor);
        System.out.println("Páginas: " + livro2.numeroPaginas);
        System.out.println("Preço: R$ " + livro2.preco);
    }
}
