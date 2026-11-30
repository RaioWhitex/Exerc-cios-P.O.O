package test;

import dominio.Filme;

// Exercício 19 – Filme longo ou curto
public class FilmeTest02 {
    public static void main(String[] args) {
        Filme filme = new Filme();
        filme.titulo = "Missão Final";
        filme.duracaoMinutos = 142;

        System.out.println(filme.titulo + " tem " + filme.duracaoMinutos + " minutos.");
        System.out.println("É um filme longo? " + filme.isFilmeLongo());
    }
}
