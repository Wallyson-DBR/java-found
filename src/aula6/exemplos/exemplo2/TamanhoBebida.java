package aula6.exemplos.exemplo2;

public enum TamanhoBebida {

    PEQUENA(200),
    MEDIA(350),
    GRANDE(1000);

    private int volume;

    TamanhoBebida(int volume) {
        this.volume = volume;
    }


}
