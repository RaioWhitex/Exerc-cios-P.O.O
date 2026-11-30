package test;

import dominio.Termometro;

// Exercício 29 – Verificar temperatura
public class TermometroTest01 {
    public static void main(String[] args) {
        Termometro termometro = new Termometro();
        termometro.temperaturaAtual = 38.5;

        double temperaturaLimite = 37.5;
        System.out.println("Temperatura atual: " + termometro.temperaturaAtual + " °C");
        System.out.println("Passou do limite de " + temperaturaLimite + " °C? "
                + termometro.passouDoLimite(temperaturaLimite));
    }
}
