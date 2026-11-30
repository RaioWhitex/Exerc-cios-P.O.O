package test;

import dominio.Estudante;
import dominio.ImpressoraEstudante;

// Exercício 31 – Imprimir dados do estudante
public class ImpressoraEstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        estudante1.nome = "Ana Souza";
        estudante1.idade = 20;
        estudante1.sexo = 'F';

        Estudante estudante2 = new Estudante();
        estudante2.nome = "Pedro Alves";
        estudante2.idade = 22;
        estudante2.sexo = 'M';

        // O mesmo método imprime qualquer estudante passado como parâmetro
        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante1);
        impressora.imprime(estudante2);
    }
}
