package test;

import dominio.Banco;
import dominio.ContaBancaria;

// Exercício 46 – Transferir dinheiro entre contas
public class BancoTest01 {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Ana Souza";
        conta1.saldo = 1000.0;

        ContaBancaria conta2 = new ContaBancaria();
        conta2.titular = "Bruno Lima";
        conta2.saldo = 500.0;

        Banco banco = new Banco();

        System.out.println("Saldos iniciais:");
        System.out.println(conta1.titular + ": R$ " + conta1.saldo);
        System.out.println(conta2.titular + ": R$ " + conta2.saldo);

        System.out.println("\nTransferindo R$ 300.0 de " + conta1.titular + " para " + conta2.titular + "...");
        banco.transferir(conta1, conta2, 300);
        System.out.println(conta1.titular + ": R$ " + conta1.saldo);
        System.out.println(conta2.titular + ": R$ " + conta2.saldo);

        System.out.println("\nTransferindo R$ 5000.0 de " + conta1.titular + " para " + conta2.titular + "...");
        banco.transferir(conta1, conta2, 5000);
        System.out.println(conta1.titular + ": R$ " + conta1.saldo);
        System.out.println(conta2.titular + ": R$ " + conta2.saldo);
    }
}
