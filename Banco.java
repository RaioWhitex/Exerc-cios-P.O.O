package dominio;

// Exercício 46
public class Banco {
    // Reaproveita podeSacar, sacar e depositar da ContaBancaria
    public void transferir(ContaBancaria origem, ContaBancaria destino, double valor) {
        if (origem.podeSacar(valor)) {
            origem.sacar(valor);
            destino.depositar(valor);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}
