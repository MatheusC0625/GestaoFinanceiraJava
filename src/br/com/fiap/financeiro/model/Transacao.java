package br.com.fiap.financeiro.model;

public class Transacao {
//essa é a classe Pai da Receita e Despesa. Herança sendo utilizada

    private double valor;
    private String descricao;
    private String categoria;

    public Transacao(double valor, String descricao, String categoria) {
        this.valor = valor;
        this.descricao = descricao;
        this.categoria = categoria;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
