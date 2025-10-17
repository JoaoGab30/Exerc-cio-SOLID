package br.com.livraria;

import br.com.livraria.model.*;
import br.com.livraria.repository.LivroRepository;
import br.com.livraria.service.*;

public class Main {
    public static void main(String[] args) {
        LivroRepository livroRepo = new LivroRepository();
        LivroService livroService = new LivroService(livroRepo);
        PedidoService pedidoService = new PedidoService();

        System.out.println("📚 Livros disponíveis:");
        livroService.listarLivros().forEach(System.out::println);

        Livro escolhido = livroService.buscarPorTitulo("Clean Code");
        Cliente cliente = new Cliente("João Gabriel", "joao@email.com");
        Pedido pedido = pedidoService.criarPedido(cliente);

        pedidoService.adicionarLivroAoPedido(pedido, escolhido, 1);
        pedidoService.finalizarPedido(pedido);
    }
}
    
