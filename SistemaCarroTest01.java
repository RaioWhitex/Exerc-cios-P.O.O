package test;

import dominio.CadastroCarro;
import dominio.Carro;
import dominio.ImpressoraCarro;

// Exercício 50 – Sistema completo simples
public class SistemaCarroTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro1, "Fusca", "1300", 1975, 70);
        cadastro.cadastrar(carro2, "Onix", "LTZ", 2023, 95);

        int limiteDaVia = 80;
        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprimir(carro1, limiteDaVia);
        impressora.imprimir(carro2, limiteDaVia);
    }
}
