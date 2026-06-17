package br.unipar.controleestoque.repository;

import br.unipar.controleestoque.infrastructure.ConnectionFactory;
import br.unipar.controleestoque.model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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
}
