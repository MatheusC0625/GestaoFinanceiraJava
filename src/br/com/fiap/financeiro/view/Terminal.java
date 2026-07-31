package br.com.fiap.financeiro.view;
import br.com.fiap.financeiro.model.Receita;
import br.com.fiap.financeiro.model.Despesa;
import javax.swing.*;

public class Terminal {
    public static void main(String[] args){
       JOptionPane.showMessageDialog(null, "Bem-vindo ao Sistema de Gestão Financeira!");

       String entrada = JOptionPane.showInputDialog("1 - Cadastrar Receita\n2 - Cadastrar Despesa\n");
       int opcao = Integer.parseInt(entrada); //transformando uma String em Int, básicão

        switch (opcao) {
            case 1:
                String valorReceita = JOptionPane.showInputDialog("Valor: ");
                double valor = Double.parseDouble(valorReceita);
                String descricaoReceita = JOptionPane.showInputDialog("Descrição: ");
                String categoriaReceita = JOptionPane.showInputDialog("Categoria: ");
                Receita receita = new Receita(valor, descricaoReceita, categoriaReceita);
                JOptionPane.showMessageDialog(null, "Aqui estão os dados da receita!\nValor: " + valorReceita + "\nDescrição: " + descricaoReceita + "\nCategoria: " + categoriaReceita);
                break;
            case 2:
                String valorDespesa = JOptionPane.showInputDialog("Valor: ");
                double valor2 = Double.parseDouble(valorDespesa);
                String descricaoDespesa = JOptionPane.showInputDialog("Descrição: ");
                String categoriaDespesa = JOptionPane.showInputDialog("Categoria: ");
                Despesa despesa = new Despesa(valor2, descricaoDespesa, categoriaDespesa);
                JOptionPane.showMessageDialog(null, "Aqui estão os dados da sua despesa!\nValor: " + valor2 + "\nDescrição: " + descricaoDespesa + "\nCategoria: " + categoriaDespesa);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opção inválida!");
        }
    }
}
