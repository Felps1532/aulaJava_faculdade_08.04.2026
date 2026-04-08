public class Produto {
    private String nome, numDeBarras;
    private float preco;

    public Produto(String nome, float preco, String numDeBarras) {
        this.nome = nome;
        this.preco = preco;
        this.numDeBarras = numDeBarras;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public String getNumDeBarras() {
        return numDeBarras;
    }

    public void setNumDeBarras(String numDeBarras) {
        this.numDeBarras = numDeBarras;
    }

    @Override
    public String toString() {
        return "Principal{" +
                "nome='" + this.nome + '\'' +
                ", preco=" + this.preco +
                '}';
    }

    @Override
    public boolean equals(Produto produto1, Produto produto2) {
        boolean ehIgual = (produto1.getNumDeBarras() == produto2.getNumDeBarras()) ? true : false;
        return ehIgual;
    }
}
