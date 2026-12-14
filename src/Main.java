public class Main {
    public static void main(String[] args) {
        Baralho baralho = new Baralho();
        baralho.iniciarBaralho();
        baralho.embaralharCartas();

        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.colocarBaralho(baralho);
        tabuleiro.exibir();

        baralho.retornaCarta(1).defineVirada(true);
        baralho.retornaCarta(2).defineVirada(true);

        tabuleiro.exibir();
    }
}