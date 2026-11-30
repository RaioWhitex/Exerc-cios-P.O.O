package dominio;

// Exercício 28
public class Funcionario {
    public String nome;
    public double salario;

    // Retorna só o valor do bônus (e não salário + bônus)
    public double calcularBonus(double porcentagemBonus) {
        return this.salario * porcentagemBonus / 100;
    }
}
