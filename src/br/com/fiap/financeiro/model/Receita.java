package br.com.fiap.financeiro.model;

public class Receita extends Transacao {

    public Receita(double valor, String descricao, String categoria) {
        super(valor, descricao, categoria);  // chama o construtor da classe pai (Transacao) e passa os dados para ela preencher
    }
}
