package test;

import dominio.Aluno;

// Exercício 40 – Atualizar nota do aluno
public class AlunoTest06 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Bruno";
        aluno.nota1 = 6.0;
        aluno.nota2 = 5.0;

        System.out.println("Notas antigas: " + aluno.nota1 + " e " + aluno.nota2 + " | Média: " + aluno.calcularMedia());

        aluno.atualizarNotas(8.0, 9.0);
        System.out.println("Notas novas: " + aluno.nota1 + " e " + aluno.nota2 + " | Média: " + aluno.calcularMedia());
    }
}
