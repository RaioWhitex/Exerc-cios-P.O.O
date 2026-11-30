package test;

import dominio.Carro;

// Exercício 24 – Mensagem da multa
public class CarroTest04 {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Onix";
        carro.velocidadeAtual = 95;

        int limiteDaVia = 80;
        String mensagem = carro.gerarMensagemMulta(limiteDaVia);

        System.out.println(carro.nome + " a " + carro.velocidadeAtual + " km/h (limite de " + limiteDaVia + " km/h): " + mensagem);
    }
}
