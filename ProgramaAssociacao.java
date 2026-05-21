public class ProgramaAssociacao {
    public static void main(String[] args) {

        Autor autor1 = new Autor();
        autor1.setNome("Machado de Assis");
        autor1.setNacionalidade("Brasileiro");

        Autor autor2 = new Autor();
        autor2.setNome("J. K. Rowling");
        autor2.setNacionalidade("Britanica");

        Capitulo cap1 = new Capitulo();
        cap1.setNumero(1);
        cap1.setTitulo("Bentinho");

        Capitulo cap2 = new Capitulo();
        cap2.setNumero(2);
        cap2.setTitulo("Do Livro");

        Capitulo cap3 = new Capitulo();
        cap3.setNumero(1);
        cap3.setTitulo("O Menino que Sobreviveu");

        Livro livro1 = new Livro();
        livro1.setTitulo("Dom Casmurro");
        livro1.setAutor(autor1);
        livro1.adicionarCapitulo(cap1);
        livro1.adicionarCapitulo(cap2);

        Livro livro2 = new Livro();
        livro2.setTitulo("Harry Potter e a Pedra Filosofal");
        livro2.setAutor(autor2);
        livro2.adicionarCapitulo(cap3);

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.setNome("Biblioteca Municipal");
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);

        biblioteca.listarAcervo();
    }
}