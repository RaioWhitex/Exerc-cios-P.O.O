package dominio;

// Exercício 31
public class ImpressoraEstudante {
    // Recebe qualquer objeto Estudante e imprime os dados dele
    public void imprime(Estudante estudante) {
        System.out.println("--------------------");
        System.out.println("Nome: " + estudante.nome);
        System.out.println("Idade: " + estudante.idade);
        System.out.println("Sexo: " + estudante.sexo);
    }
}
