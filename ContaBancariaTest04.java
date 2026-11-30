package test;

import dominio.ContaBancaria;

// Exercício 36 – Depositar na conta
public class ContaBancariaTest04 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Ana Souza";
        conta.saldo = 1000.0;

        System.out.println("Saldo antes: R$ " + conta.saldo);
        conta.depositar(250.5);
        System.out.println("Depósito de R$ 250.5 realizado.");
        System.out.println("Saldo depois: R$ " + conta.saldo);
    }
}
