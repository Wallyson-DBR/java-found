package aula6.atividades.prioridade;

import javax.swing.*;

public class Main {

    static void main() {

        String resposta;

        Tarefa tarefa1 = new Tarefa("Revisar Relatório", Prioridade.BAIXA);

        resposta = tarefa1.exebirTarefa();

        JOptionPane.showMessageDialog(null, resposta);

        int opcao = JOptionPane.showConfirmDialog(
                null,
                "Deseja mudar a prioridade da tarefa?",
                "Alterar prioridade",
                JOptionPane.YES_NO_OPTION
        );

        if (opcao == JOptionPane.YES_OPTION) {
            int opcaoif = Integer.parseInt(JOptionPane.showInputDialog("Escolha a Prioridade (0 Alta, 1 Média, 2 Baixa): "));
            if (opcaoif == 0) {
                tarefa1.alterarPrioridade(Prioridade.ALTA);
                JOptionPane.showMessageDialog(null,tarefa1.exebirTarefa());
            } else if (opcaoif == 1) {
                tarefa1.alterarPrioridade(Prioridade.MEDIA);
                JOptionPane.showMessageDialog(null,tarefa1.exebirTarefa());
            } else if (opcaoif == 2) {
                tarefa1.alterarPrioridade(Prioridade.BAIXA);
                JOptionPane.showMessageDialog(null,tarefa1.exebirTarefa());
            } else {
                JOptionPane.showMessageDialog(null, "Opção invalida");
            }

        }

    }
}