package br.com.livraria.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Livro> livros = new ArrayList<>();
    private double total;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
        total += livro.getPreco();
    }

    public double getTotal() { return total; }
    public Cliente getCliente() { return cliente; }
    public List<Livro> getLivros() { return livros; }

    @Override
    public String toString() {
        return "Pedido de " + cliente.getNome() + " - Total: R$" + total;
    }
}

