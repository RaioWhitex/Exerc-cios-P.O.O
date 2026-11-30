package test;

import dominio.Carro;

// Exercício 23 – Verificar multa do carro
public class CarroTest03 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Fusca";
        carro1.velocidadeAtual = 70;

        Carro carro2 = new Carro();
        carro2.nome = "Onix";
        carro2.velocidadeAtual = 95;

        int limiteDaVia = 80;
        System.out.println("Limite da via: " + limiteDaVia + " km/h");
        System.out.println(carro1.nome + " a " + carro1.velocidadeAtual + " km/h foi multado? " + carro1.isMultado(limiteDaVia));
        System.out.println(carro2.nome + " a " + carro2.velocidadeAtual + " km/h foi multado? " + carro2.isMultado(limiteDaVia));
    }
}
