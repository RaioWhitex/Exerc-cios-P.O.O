package test;

import dominio.Aluno;

// Exercício 10 – Classe Aluno
public class AlunoTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Marina";
        aluno.nota1 = 8.0;
        aluno.nota2 = 6.5;

        System.out.println("Nome: " + aluno.nome);
        System.out.println("Nota 1: " + aluno.nota1);
        System.out.println("Nota 2: " + aluno.nota2);
    }
}
