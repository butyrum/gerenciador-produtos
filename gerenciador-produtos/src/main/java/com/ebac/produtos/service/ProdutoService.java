package com.ebac.produtos.service;

import com.ebac.produtos.model.Produto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final List<Produto> produtos = new ArrayList<>();
    private Integer proximoId = 1;

    public ProdutoService() {
        produtos.add(new Produto(proximoId++, "Notebook", 3000.0));
        produtos.add(new Produto(proximoId++, "Mouse", 50.0));
        produtos.add(new Produto(proximoId++, "Teclado", 150.0));
    }

    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos);
    }

    public Produto buscarPorId(Integer id) {
        Optional<Produto> produto = produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
        return produto.orElse(null);
    }

    public Produto adicionar(Produto produto) {
        produto.setId(proximoId++);
        produtos.add(produto);
        return produto;
    }

    public Produto atualizar(Integer id, Produto produtoAtualizado) {
        Produto produto = buscarPorId(id);

        if (produto != null) {
            if (produtoAtualizado.getNome() != null) {
                produto.setNome(produtoAtualizado.getNome());
            }
            if (produtoAtualizado.getPreco() != null) {
                produto.setPreco(produtoAtualizado.getPreco());
            }
        }

        return produto;
    }

    public boolean deletar(Integer id) {
        return produtos.removeIf(p -> p.getId().equals(id));
    }
}
