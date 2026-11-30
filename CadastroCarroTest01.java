package test;

import dominio.CadastroCarro;
import dominio.Carro;
import dominio.ImpressoraCarro;

// Exercício 42 – Cadastrar carro
public class CadastroCarroTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro1, "Fusca", "1300", 1975, 60);
        cadastro.cadastrar(carro2, "Onix", "LTZ", 2023, 110);

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprime(carro1);
        impressora.imprime(carro2);
    }
}
