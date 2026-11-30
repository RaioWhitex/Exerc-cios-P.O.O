package test;

import dominio.Carro;

// Exercício 38 – Aumentar velocidade do carro
public class CarroTest06 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Onix";
        carro.velocidadeAtual = 40;

        System.out.println("Velocidade antes: " + carro.velocidadeAtual + " km/h");
        carro.acelerar(30);
        System.out.println("Velocidade depois de acelerar 30 km/h: " + carro.velocidadeAtual + " km/h");
    }
}
