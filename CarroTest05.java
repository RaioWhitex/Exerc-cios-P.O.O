package test;

import dominio.Carro;

// Exercício 35 – Mensagem de multa
public class CarroTest05 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Fusca";
        carro1.velocidadeAtual = 70;

        Carro carro2 = new Carro();
        carro2.nome = "Onix";
        carro2.velocidadeAtual = 95;

        int limiteDaVia = 80;
        System.out.println("Limite da via: " + limiteDaVia + " km/h");

        System.out.print(carro1.nome + " (" + carro1.velocidadeAtual + " km/h): ");
        carro1.imprimirMulta(limiteDaVia);

        System.out.print(carro2.nome + " (" + carro2.velocidadeAtual + " km/h): ");
        carro2.imprimirMulta(limiteDaVia);
    }
}
