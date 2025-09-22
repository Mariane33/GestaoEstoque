public class Produto {
    public String codigoBarras;
    public String nome;
    public int quantidade;
    public double preco;

    public Produto(String codigoBarras, String nome, int quantidade, double preco) {
        this.codigoBarras = codigoBarras;
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    // Opcional: Para facilitar a exibição
    @Override
    public String toString() {
        return "Produto{" +
                "codigoBarras='" + codigoBarras + '\'' +
                ", nome='" + nome + '\'' +
                ", quantidade=" + quantidade +
                ", preco=" + preco +
                '}';
    }
}
