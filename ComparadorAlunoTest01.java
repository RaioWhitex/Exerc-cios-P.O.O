package test;

import dominio.Aluno;
import dominio.ComparadorAluno;

// Exercício 44 – Comparar dois alunos
public class ComparadorAlunoTest01 {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Ana";
        aluno1.nota1 = 9.0;
        aluno1.nota2 = 8.0;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Bruno";
        aluno2.nota1 = 6.0;
        aluno2.nota2 = 5.0;

        ComparadorAluno comparador = new ComparadorAluno();
        Aluno melhorAluno = comparador.retornarAlunoComMaiorMedia(aluno1, aluno2); // guarda o objeto retornado

        System.out.println(aluno1.nome + ": média " + aluno1.calcularMedia());
        System.out.println(aluno2.nome + ": média " + aluno2.calcularMedia());
        System.out.println("Aluno com maior média: " + melhorAluno.nome);
    }
}
