public class Carta {
    private final int identificador;
    private final String emoji;
    private boolean encontrada;
    private boolean virada;

    public Carta(int identificador, String emoji) {
        this.identificador = identificador;
        this.emoji = emoji;
    }

    public int retornaIdentificador() {
        return identificador;
    }

    public String retornaEmoji() {
        return emoji;
    }

    public boolean retornaEncontrada() {
        return encontrada;
    }

    public boolean retornaVirada() {
        return virada;
    }

    public void defineVirada(boolean virada) {
        this.virada = virada;
    }

    public void defineEncontrada(boolean encontrada) {
        this.encontrada = encontrada;
    }
}