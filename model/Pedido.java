package model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private Cliente cliente;
    private List<Produto> produtos = new ArrayList<Produto>() ;
    private LocalDateTime dataHora;

    public double CalcularP(){
        double tot = 0;
        for (Produto produto : produtos) {
            tot += produto.getPreco();
        }
        return tot;
    }

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
          System.out.println("invalido");
        }
        if (this.produtos.size() >= 10) {
          System.out.println("apenas pedidos com menos de 10");
        }
        this.produtos.add(produto);
    }

    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public List<Produto> getProdutos() {
        return produtos;
    }
    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
    public LocalDateTime getDataHora() {
        return dataHora;
    }
    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

}
