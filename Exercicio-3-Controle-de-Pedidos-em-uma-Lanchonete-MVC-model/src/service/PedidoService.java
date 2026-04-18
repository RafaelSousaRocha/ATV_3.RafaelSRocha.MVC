package service;

import model.Pedido;
import model.Produto;

import java.util.ArrayList;

public class PedidoService {

    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public Pedido criarPedido(String data) {
        return new Pedido(data);
    }

    public void adicionarProduto(Pedido pedido, Produto produto) {
        pedido.adicionarProduto(produto);
    }

    public void finalizar(Pedido pedido) {

        if (pedido.getProdutos().size() == 0) {
            System.out.println("Pedido vazio.");
            return;
        }

        pedido.finalizar();
        pedidos.add(pedido);
    }

    public void consultarDia(String data) {

        double faturamento = 0;

        for (Pedido p : pedidos) {
            if (p.getData().equals(data)) {
                System.out.println("Pedido: R$ " + p.getValorTotal());
                faturamento += p.getValorTotal();
            }
        }

        System.out.println("Faturamento: R$ " + faturamento);
    }
}