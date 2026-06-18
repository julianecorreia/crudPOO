package br.unipar.controleestoque.repository;

import br.unipar.controleestoque.model.Produto;

import java.util.List;

public interface ProdutoRepository {

    List<Produto> listarTodos();

    Produto inserirProduto(Produto novoProduto);

}
