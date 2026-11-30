package dominio;

// Exercício 49
public class Secretaria {
    public void atualizarAluno(Aluno aluno, double nota1, double nota2) {
        aluno.atualizarNotas(nota1, nota2); // reaproveita o método do exercício 40
    }
}
