import java.util.ArrayList;
import java.util.List;

public class Livro {
    private String titulo;
    private Autor autor;
    private List<Capitulo> capitulos = new ArrayList<>();

    public String getTitulo() { return titulo; }
    public Autor getAutor() { return autor; }
    public List<Capitulo> getCapitulos() { return capitulos; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public void adicionarCapitulo(Capitulo capitulo) { capitulos.add(capitulo); }

    public void mostrarDetalhes() {
        System.out.println("Livro: " + titulo);
        System.out.println("Autor: " + autor.getNome() + " (" + autor.getNacionalidade() + ")");
        System.out.println("Capitulos:");
        for (Capitulo c : capitulos) {
            System.out.println("  " + c.getNumero() + " - " + c.getTitulo());
        }
    }
}