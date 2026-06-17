package br.unipar.controleestoque;


import br.unipar.controleestoque.model.Produto;
import br.unipar.controleestoque.repository.ProdutoRepository;
import br.unipar.controleestoque.repository.ProdutoRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>(); //lista que vai receber do banco
        ProdutoRepository produtoRepo = new ProdutoRepositoryImpl(); // é o responsável por pegar do banco

        produtos.addAll(produtoRepo.listarTodos()); // recebendo na lista a lista que vem do banco

        for (Produto produto : produtos) { // foreach percorre toda a lista, independente do tamanho
            System.out.println(produto); // imprime no console
        }
    }

}