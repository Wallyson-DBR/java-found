package aula6.exemplos.exemplo2;

public class Bebida {
    String nome;
    TamanhoBebida tamanho;

    public Bebida() {}

    public Bebida(String nome, TamanhoBebida tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
    }

    String exibirDados(){
        return "Nome: " + nome +"\n" +
                "Tamanho: " + tamanho + "\n";
           //     "Volume: " + tamanho.getVolume() + "\n";
    }

}
