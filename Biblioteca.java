import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nome;
    private List<Livro> livros = new ArrayList<>();

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public void adicionarLivro(Livro livro) { livros.add(livro); }

    public void listarAcervo() {
        System.out.println("Biblioteca: " + nome);
        System.out.println("Acervo: " + livros.size() + " livro(s)");
        for (Livro l : livros) {
            System.out.println("---");
            l.mostrarDetalhes();
        }
    }
}