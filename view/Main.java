package view;
import controller.ControladorPedido;
import model.Cliente;
import model.Produto;
import model.TipoProduto;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        cliente.setCpf("12345678");
        cliente.setNome("Roberta");
        cliente.setTelefone("11111111");

        Produto produto1 = new Produto();
        produto1.setNome("sla");
        produto1.setPreco(10.00);
        produto1.setTipo(TipoProduto.LANCHE);

        Produto produto2 = new Produto();
        produto2.setNome("sla bebida");
        produto2.setPreco(10.00);
        produto2.setTipo(TipoProduto.BEBIDA);

        Produto produto3 = new Produto();
        produto3.setNome("sla doce");
        produto3.setPreco(10.00);
        produto3.setTipo(TipoProduto.SOBREMESA);

        ControladorPedido controlarP = new ControladorPedido(cliente);
        controlarP.adicionarProduto(produto1);
        controlarP.adicionarProduto(produto2);
        controlarP.adicionarProduto(produto3);
        controlarP.finalizarPedido();
        controlarP.exibirPedido();
    }
}
