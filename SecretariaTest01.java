package test;

import dominio.Aluno;
import dominio.Secretaria;

// Exercício 49 – Atualizar situação do aluno
public class SecretariaTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Carla";
        aluno.nota1 = 4.0;
        aluno.nota2 = 3.0;

        System.out.println("Antes: média " + aluno.calcularMedia() + " - " + aluno.getSituacao());

        Secretaria secretaria = new Secretaria();
        secretaria.atualizarAluno(aluno, 7.0, 8.0);

        System.out.println("Depois: média " + aluno.calcularMedia() + " - " + aluno.getSituacao());
    }
}
