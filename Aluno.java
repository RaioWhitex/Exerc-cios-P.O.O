package dominio;

// Exercícios 10, 11, 12, 13, 34 e 40
public class Aluno {
    public String nome;
    public double nota1;
    public double nota2;

    // Exercício 11 – this = o objeto que chamou o método
    public double calcularMedia() {
        return (this.nota1 + this.nota2) / 2;
    }

    // Exercício 12 – reaproveita o calcularMedia; a comparação já resulta em true ou false
    public boolean isAprovado() {
        return calcularMedia() >= 7;
    }

    // Exercício 13
    public String getSituacao() {
        double media = calcularMedia();
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    // Exercício 34 – método void: imprime em vez de retornar (reaproveita o getSituacao)
    public void imprimirSituacao() {
        System.out.println(getSituacao());
    }

    // Exercício 40
    public void atualizarNotas(double novaNota1, double novaNota2) {
        this.nota1 = novaNota1;
        this.nota2 = novaNota2;
    }
}
