package dominio;

// Exercício 25
public class Pessoa {
    public String nome;
    public int idade;

    public boolean isMaiorDeIdade(int idadeMinima) {
        return this.idade >= idadeMinima;
    }
}
