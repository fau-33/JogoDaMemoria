public class JogoMemoria {
    private Baralho baralho;
    private Tabuleiro tabuleiro;
    private Entrada entrada;
    private boolean[] cartasEncontradas;
    private int paresEncontrados;

    public void iniciar() {
        baralho = new Baralho();
        baralho.iniciarBaralho();
        baralho.embaralharCartas();

        tabuleiro = new Tabuleiro();
        tabuleiro.colocarBaralho(baralho);
        cartasEncontradas = new boolean[baralho.retornaQuantidadeDeCartas()];

        entrada = new Entrada();
        entrada.iniciar();

        while (paresEncontrados < baralho.retornaQuantidadeDePares()) {
            tabuleiro.exibir();
            int primeira = escolherCarta("Escolha a primeira carta (1 a 16): ", -1);
            baralho.retornaCarta(primeira).defineVirada(true);
            tabuleiro.exibir();

            int segunda = escolherCarta("Escolha a segunda carta (1 a 16): ", primeira);
            baralho.retornaCarta(segunda).defineVirada(true);
            tabuleiro.exibir();

            Carta carta1 = baralho.retornaCarta(primeira);
            Carta carta2 = baralho.retornaCarta(segunda);
            if (carta1.retornaIdentificador() == carta2.retornaIdentificador()) {
                cartasEncontradas[primeira - 1] = true;
                cartasEncontradas[segunda - 1] = true;
                paresEncontrados++;
                System.out.println("Você encontrou um par!");
            } else {
                System.out.println("As cartas são diferentes.");
                carta1.defineVirada(false);
                carta2.defineVirada(false);
            }
        }

        tabuleiro.exibir();
        System.out.println("Parabéns! Você encontrou todos os pares!");
        entrada.fechar();
    }

    private int escolherCarta(String mensagem, int outraCarta) {
        while (true) {
            int numero = entrada.lerNumero(mensagem);
            if (numero < 1 || numero > baralho.retornaQuantidadeDeCartas()) {
                System.out.println("Escolha um número entre 1 e 16.");
            } else if (numero == outraCarta) {
                System.out.println("Escolha um número diferente da outra carta.");
            } else if (cartasEncontradas[numero - 1]) {
                System.out.println("Essa carta já faz parte de um par encontrado.");
            } else {
                return numero;
            }
        }
    }
}