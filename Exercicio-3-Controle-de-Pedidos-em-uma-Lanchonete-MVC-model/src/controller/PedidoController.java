package controller;

import model.Pedido;
import model.Produto;
import service.PedidoService;

public class PedidoController {

    private PedidoService service = new PedidoService();

    public Pedido criarPedido(String data) {
        return service.criarPedido(data);
    }

    public void adicionarProduto(Pedido pedido, Produto produto) {
        service.adicionarProduto(pedido, produto);
    }

    public void finalizar(Pedido pedido) {
        service.finalizar(pedido);
    }

    public void consultar(String data) {
        service.consultarDia(data);
    }
}