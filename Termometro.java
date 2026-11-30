package dominio;

// Exercício 29
public class Termometro {
    public double temperaturaAtual;

    public boolean passouDoLimite(double temperaturaLimite) {
        return this.temperaturaAtual > temperaturaLimite;
    }
}
