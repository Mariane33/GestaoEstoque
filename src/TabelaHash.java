import java.util.LinkedList;

public class TabelaHash {
    private LinkedList<Produto>[] tabela;
    private int tamanho;

    @SuppressWarnings("unchecked")
    public TabelaHash(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    private int funcaoHash(String codigoBarras) {
        // Exemplo simples: soma dos valores ASCII cos caracteres e modulo pelo tamanho
        int hash = 0;
        for (char c : codigoBarras.toCharArray()) {
            hash += c;
        }
        return hash % tamanho;
    }

    // Método para inserir um produto
    public void inserir(Produto produto) {
        int indice = funcaoHash(produto.codigoBarras);

        // Verifica se o produto já existe para evitar duplicatas (opcioanl)
        for (Produto p: tabela[indice]) {
            if (p.codigoBarras.equals(produto.codigoBarras)) {
                System.out.println("Produto com código de barras " + produto.codigoBarras + " já existe.");
                return;
            }
        }
        tabela[indice].add(produto);
        System.out.println("Produto " + produto.nome + " inserido com sucesso.");
    }

    // Método para buscar um produto
    public Produto buscar(String codigoBarras) {
        int indice = funcaoHash(codigoBarras);
        for (Produto produto : tabela[indice]) {
            if (produto.codigoBarras.equals(codigoBarras)) {
                return produto; // Produto encontrado!
            }
        }
        return null; // Produto não encontrado
    }

    // Método para atualizar a quantidade de produto
    public void atualizarQuantidade(String codigoBarras, int novaQuantidade) {
        Produto produto = buscar(codigoBarras);
        if (produto != null) {
            produto.quantidade = novaQuantidade;
            System.out.println("Estoque do produto " + produto.nome + "atualizado para " + novaQuantidade);
        } else {
            System.out.println( "Produto não encontrado para atualização.");
        }
    }
}
