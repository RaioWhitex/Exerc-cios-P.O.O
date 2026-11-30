package dominio;

// Exercício 41
public class CadastroEstudante {
    // Recebe a referência do objeto e preenche os atributos dele
    public void cadastrar(Estudante estudante, String nome, int idade, char sexo) {
        estudante.nome = nome;
        estudante.idade = idade;
        estudante.sexo = sexo;
    }
}
