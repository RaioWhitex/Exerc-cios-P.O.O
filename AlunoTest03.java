package test;

import dominio.Aluno;

// Exercício 12 – Verificar aprovação
public class AlunoTest03 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Marina";
        aluno.nota1 = 8.0;
        aluno.nota2 = 6.5;

        System.out.println("Média de " + aluno.nome + ": " + aluno.calcularMedia());
        System.out.println(aluno.nome + " foi aprovada? " + aluno.isAprovado());
    }
}
