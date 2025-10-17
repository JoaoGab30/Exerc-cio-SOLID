package br.com.livraria.service;

import br.com.livraria.model.Livro;
import br.com.livraria.repository.LivroRepository;
import java.util.List;

public class LivroService {
    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public List<Livro> listarLivros() {
        return repository.buscarTodos();
    }

    public Livro buscarPorTitulo(String titulo) {
        return repository.buscarPorTitulo(titulo);
    }
}


