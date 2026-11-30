package test;

import dominio.Aluno;

// Exercício 11 – Média do aluno
public class AlunoTest02 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Marina";
        aluno.nota1 = 8.0;
        aluno.nota2 = 6.5;

        double media = aluno.calcularMedia(); // guarda o valor que o método retornou
        System.out.println("Média de " + aluno.nome + ": " + media);
    }
}
