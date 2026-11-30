package test;

import dominio.Carro;

// Exercício 39 – Frear o carro
public class CarroTest07 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Onix";
        carro.velocidadeAtual = 50;

        System.out.println("Velocidade inicial: " + carro.velocidadeAtual + " km/h");

        carro.frear(20);
        System.out.println("Depois de frear 20 km/h: " + carro.velocidadeAtual + " km/h");

        carro.frear(50); // frear mais do que a velocidade atual
        System.out.println("Depois de frear mais 50 km/h: " + carro.velocidadeAtual + " km/h (não fica negativa)");
    }
}
