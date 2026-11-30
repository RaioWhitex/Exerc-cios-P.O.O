package test;

import dominio.Professor;

// Exercício 2 – Classe Professor
public class ProfessorTest01 {
    public static void main(String[] args) {
        Professor professor = new Professor();
        professor.nome = "Carlos Lima";
        professor.idade = 45;
        professor.disciplina = "Matemática";
        professor.salario = 5500.0;

        System.out.println("Nome: " + professor.nome);
        System.out.println("Idade: " + professor.idade);
        System.out.println("Disciplina: " + professor.disciplina);
        System.out.println("Salário: R$ " + professor.salario);
    }
}
