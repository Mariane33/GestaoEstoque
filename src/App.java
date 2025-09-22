public class App {
    public static void main(String[] args) {
        // Inicializa a tabela de espalhamento com um tamanho de 100
        TabelaHash estoque = new TabelaHash(100);

        // Cenário 1: Inserção de produtos
        System.out.println("--- Inserindo produtos ---");
        Produto p1 = new Produto("7891234567890", "Teclado Mecânico", 50, 250.00);
        Produto p2 = new Produto("7890987654321", "Mouse Gamer", 100, 120.50);
        Produto p3 = new Produto("1234567890123", "Monitor LED", 20, 950.00);

        estoque.inserir(p1);
        estoque.inserir(p2);
        estoque.inserir(p3);
        System.out.println();

        // Cenário 2: Busca por um produto (simulando a busca no caixa)
        System.out.println("--- Buscando produto ----");
        String codigoBusca = "7890987654321";
        Produto produtoEncontrado = estoque.buscar(codigoBusca);
        if (produtoEncontrado != null) {
            System.out.println("Produto encontrado! Detalhes: " + produtoEncontrado);
        } else {
            System.out.println("Produto com código de barras " + codigoBusca + "não encontrado.");
        }
        System.out.println();

        // Cenário 3: Atualização do estoque após uma venda
        System.out.println("--- Atualizando estoque ---");
        estoque.atualizarQuantidade("7891234567890", 49);
        estoque.atualizarQuantidade("1234567890123", 19);
        System.out.println();

        // Verifica o estoque atualizado
        System.out.println("--- Verificando estoque atualizado ---");
        Produto p1Atualizado = estoque.buscar("7891234567890");
        System.out.println("Novo estoque do Teclado: " + p1Atualizado.quantidade);
    }
}
