package test;

import dominio.Estudante;

// Exercício 1 – Classe Estudante
public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante = new Estudante(); // cria o objeto a partir da classe
        estudante.nome = "Ana Souza";
        estudante.idade = 20;
        estudante.sexo = 'F';

        System.out.println("Nome: " + estudante.nome);
        System.out.println("Idade: " + estudante.idade);
        System.out.println("Sexo: " + estudante.sexo);
    }
}
