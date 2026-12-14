public class Main {
    public static void main(String[] args) {
        Baralho baralho = new Baralho();
        baralho.iniciarBaralho();
        baralho.embaralharCartas();

        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.colocarBaralho(baralho);

        Entrada entrada = new Entrada();
        entrada.iniciar();

        tabuleiro.exibir();
        int primeira = escolherCarta(entrada, baralho, "Escolha a primeira carta (1 a 16): ");
        baralho.retornaCarta(primeira).defineVirada(true);
        tabuleiro.exibir();

        int segunda;
        while (true) {
            segunda = escolherCarta(entrada, baralho, "Escolha a segunda carta (1 a 16): ");
            if (segunda != primeira) {
                break;
            }
            System.out.println("Escolha um número diferente da primeira carta.");
        }

        baralho.retornaCarta(segunda).defineVirada(true);
        tabuleiro.exibir();

        entrada.fechar();
    }

    private static int escolherCarta(Entrada entrada, Baralho baralho, String mensagem) {
        while (true) {
            int numero = entrada.lerNumero(mensagem);
            if (numero >= 1 && numero <= baralho.retornaQuantidadeDeCartas()) {
                return numero;
            }
            System.out.println("Escolha um número entre 1 e 16.");
        }
    }
}