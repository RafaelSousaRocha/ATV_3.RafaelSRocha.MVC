package service;

import model.Produto;

public class ProdutoService {

    public Produto cadastrar(String nome, String descricao, double preco) {

        if (nome.isEmpty() || preco < 0) {
            return null;
        }

        return new Produto(nome, descricao, preco);
    }
}