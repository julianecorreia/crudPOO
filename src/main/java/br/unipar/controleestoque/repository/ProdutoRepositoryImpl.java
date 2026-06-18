package br.unipar.controleestoque.repository;

import br.unipar.controleestoque.infrastructure.ConnectionFactory;
import br.unipar.controleestoque.model.Produto;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProdutoRepositoryImpl implements ProdutoRepository {

    @Override
    public List<Produto> listarTodos() {
        String sql = "SELECT id, nome, descricao, estoque_atual, estoque_minimo, " +
                "ativo, dt_criacao, dt_atualizacao FROM produto ORDER BY nome";

        List<Produto> produtos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Produto prod = new Produto();

                prod.setId(rs.getInt("id"));
                prod.setNome(rs.getString("nome"));
                prod.setDescricao(rs.getString("descricao"));
                prod.setQuantidade(rs.getInt("estoque_atual"));
                prod.setQuantidadeMinima(rs.getInt("estoque_minimo"));
                prod.setAtivo(rs.getBoolean("ativo"));
                prod.setDataCriacao(rs.getObject("dt_criacao", LocalDateTime.class));
                prod.setDataAtualizacao(rs.getObject("dt_atualizacao", LocalDateTime.class));

                produtos.add(prod);
            }
            return produtos;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos ", e);
        }
    }

    @Override
    public Produto inserirProduto(Produto novoProduto) {
        String sql = "INSERT INTO produto (nome, descricao, estoque_atual, estoque_minimo, ativo) " +
                "VALUES (?, ?, ?, ?, ?) ";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, novoProduto.getNome());
            ps.setString(2, novoProduto.getDescricao());
            ps.setInt(3, novoProduto.getQuantidade());
            ps.setInt(4, novoProduto.getQuantidadeMinima());
            ps.setBoolean(5, novoProduto.getAtivo());

            ps.executeUpdate();

            try(ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    novoProduto.setId(rs.getInt(1));
                }
            }

            return novoProduto;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar produto ", e);
        }
    }
}
