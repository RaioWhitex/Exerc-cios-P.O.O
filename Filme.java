package dominio;

// Exercícios 9 e 19
public class Filme {
    public String titulo;
    public String genero;
    public int duracaoMinutos;
    public String classificacaoIndicativa; // ex.: "Livre", "12 anos", "14 anos"

    // Exercício 19
    public boolean isFilmeLongo() {
        return this.duracaoMinutos > 120;
    }
}
