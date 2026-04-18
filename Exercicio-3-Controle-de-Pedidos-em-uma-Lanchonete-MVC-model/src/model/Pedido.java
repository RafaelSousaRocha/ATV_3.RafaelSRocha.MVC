package model;

import java.util.ArrayList;

public class Pedido {

    private String data;
    private ArrayList<Produto> produtos;
    private double valorTotal;
    private boolean finalizado;

    public Pedido(String data) {
        this.data = data;
        this.produtos = new ArrayList<>();
        this.valorTotal = 0;
        this.finalizado = false;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
        valorTotal += produto.getPreco();
    }

    public String getData() {
        return data;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void finalizar() {
        finalizado = true;
    }
}