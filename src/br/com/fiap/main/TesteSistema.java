package br.com.fiap.main;

import br.com.fiap.beans.Cliente;

import javax.swing.*;

public class TesteSistema {

    static String texto(String j){
        return JOptionPane.showInputDialog(j);
    }

    static Integer inteiro(String j){
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    }

    static Double real(String j){
        return Double.parseDouble(JOptionPane.showInputDialog(j));
    }

    public static void main(String[] args) {

        Cliente objCliente = new Cliente();

        objCliente.setNome(texto("Nome"));
        objCliente.setCpf(texto("CPF"));
        objCliente.setNumeroCelular(texto("Número de Celular"));
        objCliente.setIdade(inteiro("Idade"));
        objCliente.setRenda(real("Renda"));

        System.out.println(
                objCliente
        );
    }
}
