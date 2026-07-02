package controller;

import java.time.LocalDateTime;

import model.Cliente;
import model.Pedido;
import model.PedidoView;
import model.Produto;

public class ControladorPedido {
    private Pedido pedido;
    private PedidoView view;
    private boolean finalizado;

    public ControladorPedido(Cliente cliente){
        this.pedido = new Pedido();
        this.view = new PedidoView();
        this.pedido.setCliente(cliente);
        this.finalizado = false;
    }

    public void adicionarProduto(Produto produto) {
     
        this.pedido.adicionarProduto(produto);
    }

    public void finalizarPedido() {
        this.pedido.setDataHora(LocalDateTime.now());
        this.finalizado = true;
    }

    public void exibirPedido() {
        if (!finalizado) {
            System.out.println("Pedido ainda não finalizado.");
        }
        this.view.exibirDetalhesPedido(this.pedido);
    }

    public Pedido getPedido() {
        return this.pedido;
    }
}
