package br.com.livraria.repository;

import br.com.livraria.model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroRepository {
    private final List<Livro> livros = new ArrayList<>();

    public LivroRepository() {
        livros.add(new Livro("Clean Code", "Robert C. Martin", 120.0, 5));
        livros.add(new Livro("Java Efetivo", "Joshua Bloch", 150.0, 3));
        livros.add(new Livro("O Programador Pragmático", "Andrew Hunt", 100.0, 4));
    }

    public List<Livro> buscarTodos() {
        return livros;
    }

    public Livro buscarPorTitulo(String titulo) {
        return livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }
}
