package test;

import dominio.Carro;

// Exercício 3 – Classe Carro
public class CarroTest01 {
    public static void main(String[] args) {
        // Dois objetos da mesma classe: cada um guarda os seus próprios dados
        Carro carro1 = new Carro();
        carro1.nome = "Fusca";
        carro1.modelo = "1300";
        carro1.ano = 1975;

        Carro carro2 = new Carro();
        carro2.nome = "Onix";
        carro2.modelo = "LTZ";
        carro2.ano = 2023;

        System.out.println("Carro 1");
        System.out.println("Nome: " + carro1.nome);
        System.out.println("Modelo: " + carro1.modelo);
        System.out.println("Ano: " + carro1.ano);

        System.out.println("\nCarro 2");
        System.out.println("Nome: " + carro2.nome);
        System.out.println("Modelo: " + carro2.modelo);
        System.out.println("Ano: " + carro2.ano);
    }
}
