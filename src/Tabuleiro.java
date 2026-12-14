public class Tabuleiro {
    private Baralho baralho;

    public void colocarBaralho(Baralho baralho) {
        this.baralho = baralho;
    }

    public void exibir(int paresEncontrados, int errosConsecutivos) {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("JOGO DA MEMÓRIA");
        System.out.println("Pares encontrados: " + paresEncontrados + "/" +
                baralho.retornaQuantidadeDePares());
        System.out.println("Erros consecutivos: " + errosConsecutivos + "/5\n");

        for (int numero = 1; numero <= baralho.retornaQuantidadeDeCartas(); numero++) {
            Carta carta = baralho.retornaCarta(numero);

            if (carta.retornaEncontrada() || carta.retornaVirada()) {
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