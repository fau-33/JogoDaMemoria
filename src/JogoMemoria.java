public class JogoMemoria {
    private Baralho baralho;
    private Tabuleiro tabuleiro;
    private Entrada entrada;
    private int paresEncontrados;
    private int errosConsecutivos;
    private int jogadas;
    private int errosTotais;
    private int limiteDeErros;
    private String nivelDificuldade;
    private int melhorResultado = 0;
    private long inicioDaPartida;

    public void iniciar() {
        entrada = new Entrada();
        entrada.iniciar();

        boolean jogarNovamente;
        do {
            iniciarPartida();
            jogarPartida();
            jogarNovamente = desejaJogarNovamente();
        } while (jogarNovamente);

        System.out.println("Obrigado por jogar! Até a próxima.");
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
        jogadas = 0;
        errosTotais = 0;

        escolherNivel();
        inicioDaPartida = System.currentTimeMillis();
    }

    private void escolherNivel() {
        limparTela();
        System.out.println("JOGO DA MEMÓRIA");
        System.out.println("Escolha o nível de dificuldade:");
        System.out.println("[1] Fácil (8 erros consecutivos)");
        System.out.println("[2] Médio (5 erros consecutivos)");
        System.out.println("[3] Difícil (3 erros consecutivos)\n");

        while (true) {
            int opcao = entrada.lerNumero("Digite a opção desejada (1 a 3): ");

            switch (opcao) {
                case 1:
                    nivelDificuldade = "Fácil";
                    limiteDeErros = 8;
                    return;
                case 2:
                    nivelDificuldade = "Médio";
                    limiteDeErros = 5;
                    return;
                case 3:
                    nivelDificuldade = "Difícil";
                    limiteDeErros = 3;
                    return;
                default:
                    System.out.println("Opção inválida. Escolha 1, 2 ou 3.");
            }
        }
    }

    private void jogarPartida() {
        while (!retornaSeTodosOsParesForamEncontrados() && !retornaSeLimiteDeErrosFoiAtingido()) {
            atualizarTela();

            int primeiraCarta = escolherPrimeiraCarta();
            baralho.virarCarta(primeiraCarta);

            atualizarTela();

            int segundaCarta = escolherSegundaCarta(primeiraCarta);
            baralho.virarCarta(segundaCarta);

            boolean acertou = retornaSeCartasFormamPar(primeiraCarta, segundaCarta);
            registrarResultadoDaJogada(primeiraCarta, segundaCarta, acertou);

            atualizarTela();

            if (acertou) {
                if (retornaSeTodosOsParesForamEncontrados()) {
                    break;
                }
                System.out.println("Você encontrou um par!");
            } else {
                if (retornaSeLimiteDeErrosFoiAtingido()) {
                    break;
                }

                System.out.println("As cartas são diferentes.");

                try {
                    Thread.sleep(1500);
                    baralho.esconderCartasNaoEncontradas();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        long segundos = (System.currentTimeMillis() - inicioDaPartida) / 1000;

        if (retornaSeTodosOsParesForamEncontrados()) {
            if (melhorResultado == 0 || jogadas < melhorResultado) {
                melhorResultado = jogadas;
            }
        }

        exibirResumoFinal(segundos);
    }

    private void exibirResumoFinal(long segundos) {
        if (retornaSeTodosOsParesForamEncontrados()) {
            System.out.println("Parabéns! Você encontrou todos os pares em " + jogadas + " jogadas!");
        } else {
            System.out.println("Fim de jogo! Você atingiu o limite de " + limiteDeErros + " erros consecutivos.");
        }

        System.out.println("\n========== RESUMO DA PARTIDA ==========");
        System.out.println("Dificuldade: " + nivelDificuldade);
        System.out.println("Pares encontrados: " + paresEncontrados + "/" + baralho.retornaQuantidadeDePares());
        System.out.println("Total de jogadas: " + jogadas);
        System.out.println("Erros totais: " + errosTotais);
        System.out.println("Tempo de jogo: " + segundos + " segundos");
        if (melhorResultado > 0) {
            System.out.println("Melhor resultado da sessão: " + melhorResultado + " jogadas");
        }
        System.out.println("=======================================");
    }

    private boolean desejaJogarNovamente() {
        return entrada.lerConfirmacao("\nDeseja jogar novamente? (S/N): ");
    }

    private void atualizarTela() {
        limparTela();
        tabuleiro.exibir(paresEncontrados, errosConsecutivos, limiteDeErros, jogadas, errosTotais);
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
        jogadas++;

        if (acertou) {
            Carta carta1 = baralho.retornaCarta(primeira);
            Carta carta2 = baralho.retornaCarta(segunda);
            carta1.defineEncontrada(true);
            carta2.defineEncontrada(true);
            paresEncontrados++;
            errosConsecutivos = 0;
        } else {
            errosConsecutivos++;
            errosTotais++;
        }
    }

    private boolean retornaSeTodosOsParesForamEncontrados() {
        return paresEncontrados == baralho.retornaQuantidadeDePares();
    }

    private boolean retornaSeLimiteDeErrosFoiAtingido() {
        return errosConsecutivos >= limiteDeErros;
    }

    private void limparTela() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
}