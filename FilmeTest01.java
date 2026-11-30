package test;

import dominio.Filme;

// Exercício 9 – Classe Filme
public class FilmeTest01 {
    public static void main(String[] args) {
        Filme filme = new Filme();
        filme.titulo = "Missão Final";
        filme.genero = "Ação";
        filme.duracaoMinutos = 142;
        filme.classificacaoIndicativa = "14 anos";

        System.out.println("Título: " + filme.titulo);
        System.out.println("Gênero: " + filme.genero);
        System.out.println("Duração: " + filme.duracaoMinutos + " minutos");
        System.out.println("Classificação indicativa: " + filme.classificacaoIndicativa);
    }
}
