package br.com.fiap.loja.view;

import br.com.fiap.loja.model.Produto;
import br.com.fiap.loja.model.ProdutoDigital;
import br.com.fiap.loja.model.ProdutoFisico;

import javax.swing.*;

public class Terminal {

    public static void main(String[] args) {
        //Instanciar um produto fisico
        Produto celular = new ProdutoFisico("Nokia p43", 1000,
                "012312312", 5, 5);
        //Ler o desconto
        int porcentagem = Integer.parseInt(JOptionPane.showInputDialog("Digite a % de desconto"));
        //Calcular e exibir o preço final
        System.out.println(celular.calcularDesconto(porcentagem));

        float valor = Float.parseFloat(JOptionPane.showInputDialog("Digite o valor de desconto"));
        System.out.println(celular.calcularDesconto(valor));

        String cupom = JOptionPane.showInputDialog("Digite o cupom");
        System.out.println(celular.calcularDesconto(cupom));

        System.out.println(celular);

        //Validar o tipo de objeto que está em uma variável
        if (celular instanceof ProdutoFisico)
            System.out.println("É um produto fisico");
        else if (celular instanceof ProdutoDigital)
            System.out.println("É um produto digital");

    }//main
}//class
