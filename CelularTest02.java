package test;

import dominio.Celular;

// Exercício 20 – Celular premium
public class CelularTest02 {
    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "S25";
        celular1.preco = 4500.0;

        Celular celular2 = new Celular();
        celular2.marca = "Motorola";
        celular2.modelo = "Moto G";
        celular2.preco = 1200.0;

        System.out.println(celular1.marca + " " + celular1.modelo + " (R$ " + celular1.preco + ") é premium? " + celular1.isPremium());
        System.out.println(celular2.marca + " " + celular2.modelo + " (R$ " + celular2.preco + ") é premium? " + celular2.isPremium());
    }
}
