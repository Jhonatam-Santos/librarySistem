import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Produto> catalogo = new ArrayList<Produto>();
        Carrinho carrinho = new Carrinho();
        catalogo.add(new Produto("Arroz", 30));
        catalogo.add(new Produto("Macarrão", 20.3));
        catalogo.add(new Produto("Suco", 5.4));
        catalogo.add(new Produto("Farinha", 10.56));
        catalogo.add(new Produto("Maçã KG", 8.9));
        int opt = 0;
        do {
            System.out.println("1: Adicionar produto; 2: remover produto; 3: listar produtos do carrinho; 4: Remover Produtos; 0: Encerrar;");
            opt = sc.nextInt();
            int optProduto = 0;
            if (opt == 1) {
                do {
                    for (int i = 0; i < catalogo.size(); i++) {
                        Produto produto = catalogo.get(i);
                        System.out.println((i + 1) + " Nome: " + produto.getNome() + "; Preço: " + produto.getPreco());
                    }
                    System.out.println("Selecione um produto pelo número dele (0 para sair): ");
                    optProduto = sc.nextInt();
                    if (optProduto != 0 && optProduto <= catalogo.size()) {
                        carrinho.adicionarProduto(catalogo.get(optProduto-1));
                    }
                } while (optProduto != 0);
            } else if (opt == 2) {
                do {
                    for (int i = 0; i < carrinho.getProdutos().size(); i++) {
                        Produto produto = carrinho.getProdutos().get(i);
                        System.out.println((i + 1) + " Nome: " + produto.getNome() + "; Preço: " + produto.getPreco());
                    }
                    System.out.println("Selecione um produto pelo número dele (0 para sair): ");
                    optProduto = sc.nextInt();
                    if (optProduto != 0 && optProduto <= carrinho.getProdutos().size()) {
                        carrinho.removerProduto(carrinho.getProdutos().get(optProduto-1));
                    }
                } while (optProduto != 0);
            } else if (opt == 3) {
                carrinho.produtosCarrinho();
            } else if (opt == 4) {
                System.out.println("Valor Total Carrinho: " + carrinho.valorTotal());
            }
        } while (opt != 0);
    }
}
