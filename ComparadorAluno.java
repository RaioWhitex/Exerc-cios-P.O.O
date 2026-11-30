package dominio;

// Exercício 44
public class ComparadorAluno {
    // Retorna o próprio objeto Aluno (em caso de empate, retorna o aluno1)
    public Aluno retornarAlunoComMaiorMedia(Aluno aluno1, Aluno aluno2) {
        if (aluno1.calcularMedia() >= aluno2.calcularMedia()) {
            return aluno1;
        } else {
            return aluno2;
        }
    }
}
