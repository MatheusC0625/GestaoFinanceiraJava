package br.com.fiap.financeiro.view;
import javax.swing.*;

public class Terminal {
    public static void main(String[] args){
       JOptionPane.showMessageDialog(null, "Bem-vindo ao Sistema de Gestão Financeira!");

       String entrada = JOptionPane.showInputDialog("1 - Cadastrar Receita\n2 - Cadastrar Despesa\n");
       int opcao = Integer.parseInt(entrada); //transformando uma String em Int, básicão


    }
}
