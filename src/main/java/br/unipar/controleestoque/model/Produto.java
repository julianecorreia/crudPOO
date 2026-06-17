package br.unipar.controleestoque.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Produto {

    private Integer id;
    private String nome;
    private String descricao;
    private Integer quantidade;
    private Integer quantidadeMinima;
    private Boolean ativo;

    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    public Produto() { }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Integer getQuantidadeMinima() {
        return quantidadeMinima;
    }

    public void setQuantidadeMinima(Integer quantidadeMinima) {
        this.quantidadeMinima = quantidadeMinima;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    @Override
    public String toString() {
        return "Produto { \n" +
                "id=" + id + "\n" +
                "nome=" + nome + "\n" +
                "descricao=" + descricao + "\n" +
                "quantidade=" + quantidade + "\n" +
                "quantidadeMinima=" + quantidadeMinima + "\n" +
                "ativo=" + ativo + "\n" +
                "dataCriacao=" + dataCriacao + "\n" +
                "dataAtualizacao=" + dataAtualizacao + "\n" +
                '}';
    }
}
