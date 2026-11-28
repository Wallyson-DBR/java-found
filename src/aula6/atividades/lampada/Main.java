package aula6.atividades.lampada;

import javax.swing.*;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {

        String resposta;

        Lampada lampada1 = new Lampada("Sala", EstadoLampada.DESLIGADA);

        resposta = lampada1.exibirDados();

        JOptionPane.showMessageDialog(null, resposta);

        String ligar = JOptionPane.showInputDialog("Ligar a lampada da sala?");

        if (Objects.equals(ligar, "sim")) {
            lampada1.ligar();

            resposta = lampada1.exibirDados();

            JOptionPane.showMessageDialog(null, resposta);
        } else {
            JOptionPane.showMessageDialog(null, resposta);
        }
    }
}