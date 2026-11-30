package test;

import dominio.Funcionario;

// Exercício 28 – Verificar bônus do funcionário
public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.nome = "Marcos";
        funcionario.salario = 3000.0;

        System.out.println("Salário de " + funcionario.nome + ": R$ " + funcionario.salario);
        System.out.println("Bônus de 10%: R$ " + funcionario.calcularBonus(10));
    }
}
