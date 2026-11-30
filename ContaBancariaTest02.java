package test;

import dominio.ContaBancaria;

// Exercício 17 – Conta bancária com saldo positivo
public class ContaBancariaTest02 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Ana Souza";
        conta.numeroConta = "12345-6";
        conta.saldo = 1500.0;

        System.out.println("Saldo: R$ " + conta.saldo);
        System.out.println("A conta tem saldo? " + conta.temSaldo());
    }
}
