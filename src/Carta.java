public class Carta {
    private final int identificador;
    private final String emoji;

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
}
