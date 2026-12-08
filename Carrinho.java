import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Carrinho {
    private final List<Produto> produtos;

    public Carrinho () {
        this.produtos = new ArrayList<Produto>();
    }

    public List<Produto> getProdutos() {
        return List.copyOf(this.produtos);
    }

    public void produtosCarrinho() {
        System.out.println("Carrinho: ");
        for (Produto produto : getProdutos()) {
            System.out.println("Nome: " + produto.getNome() + "; Preço: " + produto.getPreco() + ";");
        }
    }

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo");
        }
        this.produtos.add(produto);
    }

    public void removerProduto(Produto produto) {
        this.produtos.remove(produto);
    }

    public double valorTotal() {
        double valorTotal = 0;
        for (Produto produto : produtos) {
            valorTotal += produto.getPreco();
        }
        return valorTotal;
    }


}
