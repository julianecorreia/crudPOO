package br.unipar.controleestoque.service;

import br.unipar.controleestoque.model.Produto;
import br.unipar.controleestoque.repository.ProdutoRepository;
import br.unipar.controleestoque.repository.ProdutoRepositoryImpl;

import java.util.List;

public class ProdutoService {
    //responsavel pelas regras de negócio

    private ProdutoRepository prodRepo;

    public ProdutoService() {
        this.prodRepo = new ProdutoRepositoryImpl();
    }

    public List<Produto> listarTodosProdutos() {
        return prodRepo.listarTodos();
    }

    public Produto inserirNovoProduto(Produto prodNovo) throws Exception {
        validarProduto(prodNovo);

        return prodRepo.inserirProduto(prodNovo);
    }

    private void validarProduto(Produto produto) throws Exception {
        if (produto == null) {
            throw new Exception("Produto obrigatório");
        }

        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new Exception("Informe o nome do produto");
        }

        if (produto.getNome().length() < 2) {
            throw new Exception(
                    "O nome do produto precisa ter pelo menos 2 caracteres");
        }

        if (produto.getQuantidade() == null || produto.getQuantidade() < 0) {
            throw new Exception(
                    "O estoque atual não pode ser negativo");
        }

        if (produto.getQuantidadeMinima() == null || produto.getQuantidadeMinima() < 0) {
            throw new Exception(
                    "O estoque mínimo não pode ser negativo");
        }
    }
}
