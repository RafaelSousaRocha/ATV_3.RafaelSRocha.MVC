import controller.PedidoController;
import model.Pedido;
import model.Produto;
import service.ProdutoService;

public class Main {

  public static void main(String[] args) {

    ProdutoService produtoService = new ProdutoService();
    PedidoController controller = new PedidoController();

    Produto p1 = produtoService.cadastrar("X-Burger", "Hamburguer", 18);
    Produto p2 = produtoService.cadastrar("Refrigerante", "Lata", 6);

    Pedido pedido = controller.criarPedido("18/04/2026");

    controller.adicionarProduto(pedido, p1);
    controller.adicionarProduto(pedido, p2);

    controller.finalizar(pedido);

    controller.consultar("18/04/2026");
  }
}