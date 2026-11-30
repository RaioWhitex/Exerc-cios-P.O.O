package test;

import dominio.ContaBancaria;

// Exercício 37 – Sacar da conta
public class ContaBancariaTest05 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Ana Souza";
        conta.saldo = 1000.0;

        System.out.println("Saldo inicial: R$ " + conta.saldo);

        System.out.println("\nSacando R$ 300.0...");
        conta.sacar(300);
        System.out.println("Saldo: R$ " + conta.saldo);

        System.out.println("\nSacando R$ 2000.0...");
        conta.sacar(2000); // maior que o saldo: o próprio método avisa
        System.out.println("Saldo: R$ " + conta.saldo);
    }
}
