public class CD extends Produto {
    private int numeroFaixas;

    public CD(String nome, float preco, String numDeBarras, int numeroFaixas) {
        super(nome, preco, numDeBarras);
        this.numeroFaixas = numeroFaixas;
    }

    public int getNumeroFaixas() {
        return numeroFaixas;
    }

    public void setNumeroFaixas(int numeroFaixas) {
        this.numeroFaixas = numeroFaixas;
    }

    @Override
    public String toString() {
        return super.toString() + " + CD{" +
                "numeroFaixas=" + this.numeroFaixas +
                '}';
    }
}
