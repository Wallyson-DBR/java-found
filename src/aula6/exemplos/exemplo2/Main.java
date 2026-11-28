package aula6.exemplos.exemplo2;

import javax.swing.*;

public class Main {

    static void main() {

        String resposta;

        Bebida bebida1 = new Bebida("Suco", TamanhoBebida.PEQUENA);
        Bebida bebida2 = new Bebida("Suco", TamanhoBebida.MEDIA);
        Bebida bebida3 = new Bebida("Suco", TamanhoBebida.GRANDE);

        resposta = bebida1.exibirDados() + bebida2.exibirDados() + bebida3.exibirDados();

        JOptionPane.showMessageDialog(null, resposta);

    }

}
