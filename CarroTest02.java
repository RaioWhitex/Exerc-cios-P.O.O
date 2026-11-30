package test;

import dominio.Carro;

// Exercício 16 – Carro antigo ou novo
public class CarroTest02 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Fusca";
        carro1.modelo = "1300";
        carro1.ano = 1975;

        Carro carro2 = new Carro();
        carro2.nome = "Onix";
        carro2.modelo = "LTZ";
        carro2.ano = 2023;

        System.out.println(carro1.nome + " (" + carro1.ano + "): " + carro1.verificarIdadeDoCarro());
        System.out.println(carro2.nome + " (" + carro2.ano + "): " + carro2.verificarIdadeDoCarro());
    }
}
