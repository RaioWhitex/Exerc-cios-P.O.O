package dominio;

// Exercícios 32 e 50
public class ImpressoraCarro {

    // Exercício 32
    public void imprime(Carro carro) {
        System.out.println("--------------------");
        System.out.println("Nome: " + carro.nome);
        System.out.println("Modelo: " + carro.modelo);
        System.out.println("Ano: " + carro.ano);
        System.out.println("Velocidade atual: " + carro.velocidadeAtual + " km/h");
    }

    // Exercício 50 – reaproveita o imprime e acrescenta a verificação da multa
    public void imprimir(Carro carro, int limiteDaVia) {
        imprime(carro);
        System.out.println("Limite da via: " + limiteDaVia + " km/h");
        System.out.println("Situação: " + carro.gerarMensagemMulta(limiteDaVia));
    }
}
