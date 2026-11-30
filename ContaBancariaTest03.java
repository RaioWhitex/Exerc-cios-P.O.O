package test;

import dominio.ContaBancaria;

// Exercício 26 – Verificar limite de saque
public class ContaBancariaTest03 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Ana Souza";
        conta.saldo = 1000.0;

        System.out.println("Saldo: R$ " + conta.saldo);
        System.out.println("Pode sacar R$ 500.0? " + conta.podeSacar(500));
        System.out.println("Pode sacar R$ 1000.0? " + conta.podeSacar(1000));
        System.out.println("Pode sacar R$ 1500.0? " + conta.podeSacar(1500));
    }
}
