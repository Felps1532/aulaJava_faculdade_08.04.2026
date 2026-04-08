public class DVD extends Produto {
    private float duracao;

    // Construtor completo
    public DVD(String nome, float preco, String numDeBarras, float duracao) {
        super(nome, preco, numDeBarras);
        this.duracao = duracao;
    }

    public float getDuracao() {
        return duracao;
    }

    public void setDuracao(float duracao) {
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return super.toString() + " + DVD{" +
                "duracao=" + this.duracao +
                '}';
    }
}
