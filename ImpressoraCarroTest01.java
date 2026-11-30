package test;

import dominio.Carro;
import dominio.ImpressoraCarro;

// Exercício 32 – Imprimir dados do carro
public class ImpressoraCarroTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Fusca";
        carro1.modelo = "1300";
        carro1.ano = 1975;
        carro1.velocidadeAtual = 60;

        Carro carro2 = new Carro();
        carro2.nome = "Onix";
        carro2.modelo = "LTZ";
        carro2.ano = 2023;
        carro2.velocidadeAtual = 110;

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprime(carro1);
        impressora.imprime(carro2);
    }
}
