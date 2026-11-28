package aula6.atividades.prioridade;

public class Tarefa {

    String descricao;
    Prioridade prioridade;

    public Tarefa() {}

    public Tarefa(String descricao, Prioridade prioridade) {
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public void alterarPrioridade(Prioridade prioridade){
        this.prioridade = prioridade;
    }

    public String exebirTarefa(){
        return "Descricão: " + descricao + "\n" +
                "Prioridade: " + prioridade + "\n";
    }

}
