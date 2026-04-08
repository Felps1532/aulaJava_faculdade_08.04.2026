public class Livro extends Produto {
    private String autor;

    public Livro(String nome, float preco, String numDeBarras, String autor) {
        super(nome, preco, numDeBarras);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return super.toString() + " + Livro{" +
                "autor='" + this.autor + '\'' +
                '}';
    }
}
