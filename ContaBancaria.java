package dominio;

// Exercícios 7, 17, 26, 36 e 37
public class ContaBancaria {
    public String titular;
    public String numeroConta;
    public double saldo;

    // Exercício 17 – a comparação já resulta em true ou false
    public boolean temSaldo() {
        return this.saldo > 0;
    }

    // Exercício 26
    public boolean podeSacar(double valorSaque) {
        return valorSaque <= this.saldo;
    }

    // Exercício 36
    public void depositar(double valor) {
        this.saldo += valor;
    }

    // Exercício 37 (reaproveita o podeSacar)
    public void sacar(double valor) {
        if (podeSacar(valor)) {
            this.saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}
