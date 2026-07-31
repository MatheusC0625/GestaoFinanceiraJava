package br.com.fiap.financeiro.model;

public class Despesa extends Transacao {

    public Despesa(double valor, String descricao, String categoria) {
        super(valor, descricao, categoria);
    }
}