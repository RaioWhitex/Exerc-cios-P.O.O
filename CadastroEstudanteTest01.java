package test;

import dominio.CadastroEstudante;
import dominio.Estudante;
import dominio.ImpressoraEstudante;

// Exercício 41 – Cadastrar estudante
public class CadastroEstudanteTest01 {
    public static void main(String[] args) {
        // Objetos "vazios": os atributos ainda estão com os valores padrão (null, 0...)
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        CadastroEstudante cadastro = new CadastroEstudante();
        cadastro.cadastrar(estudante1, "Ana Souza", 20, 'F');
        cadastro.cadastrar(estudante2, "Pedro Alves", 22, 'M');

        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante1);
        impressora.imprime(estudante2);
    }
}
