package test;

import dominio.Pessoa;

// Exercício 25 – Verificar maioridade
public class PessoaTest01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Lucas";
        pessoa.idade = 20;

        System.out.println(pessoa.nome + " tem " + pessoa.idade + " anos.");
        System.out.println("É maior de idade? " + pessoa.isMaiorDeIdade(18));
    }
}
