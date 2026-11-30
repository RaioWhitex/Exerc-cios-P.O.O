package dominio;

// Exercício 47
public class Oficina {
    // Funciona porque o método recebe a REFERÊNCIA dos objetos:
    // alterar carro1 e carro2 aqui dentro altera os carros originais
    public void trocarVelocidades(Carro carro1, Carro carro2) {
        double temporario = carro1.velocidadeAtual;
        carro1.velocidadeAtual = carro2.velocidadeAtual;
        carro2.velocidadeAtual = temporario;
    }
}
