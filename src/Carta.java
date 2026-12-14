public class Carta {
    private final int identificador;
    private final String emoji;
    private boolean virada;

    public Carta(int identificador, String emoji) {
        this.identificador = identificador;
        this.emoji = emoji;
    }

    public int retornaIdentificador() {
        return identificador;
    }

    public boolean retornaVirada() {
        return virada;
    }

    public void defineVirada(boolean virada) {
        this.virada = virada;
    }

    public String retornaEmoji() {
        return emoji;
    }
}
