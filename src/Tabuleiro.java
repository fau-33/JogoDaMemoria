public class Tabuleiro {
    private Baralho baralho;

    public void colocarBaralho(Baralho baralho) {
        this.baralho = baralho;
    }

    public void exibir() {
        System.out.println("JOGO DA MEMÓRIA\n");

        for (int numero = 1; numero <= baralho.retornaQuantidadeDeCartas(); numero++) {
            Carta carta = baralho.retornaCarta(numero);

            if (carta.retornaVirada()) {
                System.out.printf("[%s] ", carta.retornaEmoji());
            } else {
                System.out.printf("[%02d] ", numero);
            }

            if (numero % 4 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }
}