package aula6.atividades.lampada;

public class Lampada {

    String ambiente;
    EstadoLampada estado;

    public Lampada() {}

    public Lampada(String ambiente, EstadoLampada estado) {
        this.ambiente = ambiente;
        this.estado = estado;
    }

    public void ligar(){
        estado = EstadoLampada.LIGADA;
    }

    public String exibirDados(){
        return "Ambiente: " + ambiente + "\n"+
                "Estado: " + getEstado() + "\n";
    }

    public EstadoLampada getEstado() {
        return estado;
    }
}
