package test;

import dominio.Aluno;

// Exercício 34 – Mensagem de aprovação
public class AlunoTest05 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Bruno";
        aluno.nota1 = 6.0;
        aluno.nota2 = 5.0;

        System.out.println("Média de " + aluno.nome + ": " + aluno.calcularMedia());
        System.out.print("Situação: ");
        aluno.imprimirSituacao(); // método void: ele mesmo imprime, não retorna nada
    }
}
