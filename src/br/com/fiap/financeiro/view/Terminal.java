package br.com.fiap.financeiro.view;
import br.com.fiap.financeiro.model.Receita;
import br.com.fiap.financeiro.model.Despesa;
import javax.swing.*;

public class Terminal {
    public static void main(String[] args){
        JOptionPane.showMessageDialog(null, "Bem-vindo ao Sistema de Gestão Financeira!");

        int opcao;
        do {  //adicionando um do while para o sistema não parar abruptamente após o fim de um registro do usuário
            String entrada = JOptionPane.showInputDialog("1 - Cadastrar Receita\n2 - Cadastrar Despesa\n3 - Sair");
            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    String valorReceita = JOptionPane.showInputDialog("Valor: ");
                    double valor = Double.parseDouble(valorReceita);
                    String descricaoReceita = JOptionPane.showInputDialog("Descrição: ");

                    String entradaCategoria = JOptionPane.showInputDialog("Categoria:\n1 - Alimentação\n2 - Transporte\n3 - Salário\n4 - Lazer");
                    int opcaoCategoria = Integer.parseInt(entradaCategoria);
                    String categoriaReceita = "";
                    switch (opcaoCategoria) {
                        case 1: categoriaReceita = "Alimentação"; break;
                        case 2: categoriaReceita = "Transporte"; break;
                        case 3: categoriaReceita = "Salário"; break;
                        case 4: categoriaReceita = "Lazer"; break;
                    }
                    Receita receita = new Receita(valor, descricaoReceita, categoriaReceita);
                    JOptionPane.showMessageDialog(null, "Receita cadastrada!\nValor: " + receita.getValor() + "\nDescrição: " + receita.getDescricao() + "\nCategoria: " + receita.getCategoria());
                    break;

                case 2:
                    String valorDespesa = JOptionPane.showInputDialog("Valor: ");
                    double valor2 = Double.parseDouble(valorDespesa);
                    String descricaoDespesa = JOptionPane.showInputDialog("Descrição: ");

                    String entradaCategoriaDespesa = JOptionPane.showInputDialog("Categoria:\n1 - Alimentação\n2 - Transporte\n3 - Salário\n4 - Lazer");
                    int opcaoCategoriaDespesa = Integer.parseInt(entradaCategoriaDespesa);
                    String categoriaDespesa = "";
                    switch (opcaoCategoriaDespesa) {
                        case 1: categoriaDespesa = "Alimentação"; break;
                        case 2: categoriaDespesa = "Transporte"; break;
                        case 3: categoriaDespesa = "Salário"; break;
                        case 4: categoriaDespesa = "Lazer"; break;
                    }
                    Despesa despesa = new Despesa(valor2, descricaoDespesa, categoriaDespesa);
                    JOptionPane.showMessageDialog(null, "Despesa cadastrada!\nValor: " + despesa.getValor() + "\nDescrição: " + despesa.getDescricao() + "\nCategoria: " + despesa.getCategoria());
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Até mais!");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        } while (opcao != 3); // repete as escolhas até o usuário escolher sair
    }
}