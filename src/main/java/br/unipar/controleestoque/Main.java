package br.unipar.controleestoque;


import br.unipar.controleestoque.model.Produto;
import br.unipar.controleestoque.repository.ProdutoRepository;
import br.unipar.controleestoque.repository.ProdutoRepositoryImpl;
import br.unipar.controleestoque.service.ProdutoService;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        ProdutoService service = new ProdutoService();

        Produto novo = new Produto();
        novo.setNome("Teclado");
        novo.setDescricao("Mecanico mais de mil reais");
        novo.setQuantidade(2);
        novo.setQuantidadeMinima(1);
        novo.setAtivo(false);

        novo = service.inserirNovoProduto(novo);

        System.out.println(novo);

    }

}