package model;
import java.util.List;

public class PedidoView {
    public void exibirDetalhesPedido(Pedido pedido){
        if (pedido == null) {
            System.out.println("Pedido nulo.");
            return;
        }

        Cliente cliente = pedido.getCliente();
        if (cliente != null) {
            System.out.println("cpf: " + cliente.getCpf());
            System.out.println("nome: " + cliente.getNome());
            System.out.println("telefone: " + cliente.getTelefone());
        }

        List<Produto> produtos = pedido.getProdutos();
        if (produtos == null || produtos.isEmpty()) {
            System.out.println("Produtos: nenhum produto.");
        } else {
            System.out.println("Produtos:");
            for (Produto produto : produtos) {
                System.out.println("nome pedido: " + produto.getNome());
                System.out.println("tipo: " + produto.getTipo());
                System.out.println("preco: " + produto.getPreco());
            }
        }

        System.out.println("total: " + pedido.CalcularP());
        System.out.println("hora: " + pedido.getDataHora());
    }
}
