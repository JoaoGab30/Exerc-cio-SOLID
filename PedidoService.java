package br.com.livraria.service;

import br.com.livraria.model.Cliente;
import br.com.livraria.model.Livro;
import br.com.livraria.model.Pedido;

public class PedidoService {

    public Pedido criarPedido(Cliente cliente) {
        return new Pedido(cliente);
    }

    public void adicionarLivroAoPedido(Pedido pedido, Livro livro, int quantidade) {
        livro.reduzirEstoque(quantidade);
        pedido.adicionarLivro(livro);
    }

    public void finalizarPedido(Pedido pedido) {
        System.out.println("Pedido finalizado: " + pedido);
    }
}
