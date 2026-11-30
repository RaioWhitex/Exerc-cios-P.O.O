package test;

import dominio.ContaBancaria;

// Exercício 7 – Classe ContaBancaria
public class ContaBancariaTest01 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Ana Souza";
        conta.numeroConta = "12345-6";
        conta.saldo = 1500.0;

        System.out.println("Titular: " + conta.titular);
        System.out.println("Número da conta: " + conta.numeroConta);
        System.out.println("Saldo: R$ " + conta.saldo);
    }
}
