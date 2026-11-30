package test;

import dominio.Carro;
import dominio.Oficina;

// Exercício 47 – Trocar velocidades entre carros
public class OficinaTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Fusca";
        carro1.velocidadeAtual = 60;

        Carro carro2 = new Carro();
        carro2.nome = "Onix";
        carro2.velocidadeAtual = 110;

        System.out.println("Antes da troca:");
        System.out.println(carro1.nome + ": " + carro1.velocidadeAtual + " km/h");
        System.out.println(carro2.nome + ": " + carro2.velocidadeAtual + " km/h");

        Oficina oficina = new Oficina();
        oficina.trocarVelocidades(carro1, carro2);

        System.out.println("\nDepois da troca:");
        System.out.println(carro1.nome + ": " + carro1.velocidadeAtual + " km/h");
        System.out.println(carro2.nome + ": " + carro2.velocidadeAtual + " km/h");
    }
}
