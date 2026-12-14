public class JogoMemoria {
    private static final int LIMITE_DE_ERROS = 5;

    private Baralho baralho;
    private Tabuleiro tabuleiro;
    private Entrada entrada;
    private int paresEncontrados;
    private int errosConsecutivos;

    public void iniciar() {
        entrada = new Entrada();
        entrada.iniciar();

        iniciarPartida();
        jogarPartida();
        entrada.fechar();
    }

    private void iniciarPartida() {
        baralho = new Baralho();
        baralho.iniciarBaralho();
        baralho.embaralharCartas();

        tabuleiro = new Tabuleiro();
        tabuleiro.colocarBaralho(baralho);

        paresEncontrados = 0;
        errosConsecutivos = 0;
    }

    private void jogarPartida() {
        while (!retornaSeTodosOsParesForamEncontrados() && !retornaSeLimiteDeErrosFoiAtingido()) {
            atualizarTela(paresEncontrados, errosConsecutivos);

            int primeiraCarta = escolherPrimeiraCarta();
            baralho.virarCarta(primeiraCarta);

            atualizarTela(paresEncontrados, errosConsecutivos);

            int segundaCarta = escolherSegundaCarta(primeiraCarta);
            baralho.virarCarta(segundaCarta);

            boolean acertou = retornaSeCartasFormamPar(primeiraCarta, segundaCarta);
            registrarResultadoDaJogada(primeiraCarta, segundaCarta, acertou);

            atualizarTela(paresEncontrados, errosConsecutivos);

            if (acertou) {
                System.out.println("Você encontrou um par!");
            } else {
                System.out.println("As cartas são diferentes.");

                try {
                    Thread.sleep(1500);
                    baralho.esconderCartasNaoEncontradas();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        if (retornaSeTodosOsParesForamEncontrados()) {
            limparTela();
            tabuleiro.exibir(paresEncontrados, errosConsecutivos);
            System.out.println("Parabéns! Você encontrou todos os pares!");
        } else {
            System.out.println("Fim de jogo! Você errou 5 vezes consecutivas.");
        }
    }

    private void atualizarTela(int paresEncontrados, int errosConsecutivos) {
        limparTela();
        tabuleiro.exibir(paresEncontrados, errosConsecutivos);
    }

    private int escolherPrimeiraCarta() {
        while (true) {
            int numero = entrada.lerNumero("Escolha a primeira carta (1 a 16): ");

            if (numero < 1 || numero > baralho.retornaQuantidadeDeCartas()) {
                System.out.println("Escolha um número entre 1 e 16.");
            } else if (!retornaSeCartaEstaDisponivel(numero)) {
                System.out.println("Essa carta já faz parte de um par encontrado.");
            } else {
                return numero;
            }
        }
    }

    private int escolherSegundaCarta(int primeiraCarta) {
        while (true) {
            int numero = entrada.lerNumero("Escolha a segunda carta (1 a 16): ");

            if (numero < 1 || numero > baralho.retornaQuantidadeDeCartas()) {
                System.out.println("Escolha um número entre 1 e 16.");
            } else if (numero == primeiraCarta) {
                System.out.println("Escolha um número diferente da primeira carta.");
            } else if (!retornaSeCartaEstaDisponivel(numero)) {
                System.out.println("Essa carta já faz parte de um par encontrado.");
            } else {
                return numero;
            }
        }
    }

    private boolean retornaSeCartaEstaDisponivel(int numero) {
        Carta carta = baralho.retornaCarta(numero);
        return carta != null && !carta.retornaEncontrada();
    }

    private boolean retornaSeCartasFormamPar(int primeira, int segunda) {
        Carta carta1 = baralho.retornaCarta(primeira);
        Carta carta2 = baralho.retornaCarta(segunda);
        return carta1.retornaIdentificador() == carta2.retornaIdentificador();
    }

    private void registrarResultadoDaJogada(int primeira, int segunda, boolean acertou) {
        if (acertou) {
            Carta carta1 = baralho.retornaCarta(primeira);
            Carta carta2 = baralho.retornaCarta(segunda);
            carta1.defineEncontrada(true);
            carta2.defineEncontrada(true);
            paresEncontrados++;
            errosConsecutivos = 0;
        } else {
            errosConsecutivos++;
        }
    }

    private boolean retornaSeTodosOsParesForamEncontrados() {
        return paresEncontrados == baralho.retornaQuantidadeDePares();
    }

    private boolean retornaSeLimiteDeErrosFoiAtingido() {
        return errosConsecutivos == LIMITE_DE_ERROS;
    }

    private void limparTela() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
}