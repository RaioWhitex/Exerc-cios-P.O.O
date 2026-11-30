package dominio;

// Exercícios 6 e 20
public class Celular {
    public String marca;
    public String modelo;
    public int armazenamento; // em GB
    public double preco;

    // Exercício 20
    public boolean isPremium() {
        return this.preco >= 4000;
    }
}
