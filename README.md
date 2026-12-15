# Jogo da Memória em Java (Terminal)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/Arquitetura-POO-0A66C2?style=for-the-badge)
![Terminal](https://img.shields.io/badge/Interface-Terminal%20ANSI-181717?style=for-the-badge&logo=gnubash&logoColor=white)

![Jogo da Memória em Java](assets/jogo_memoria_java_devmedia.jpeg)

Jogo da memória 4x4 desenvolvido em Java para execução no terminal, construído passo a passo seguindo a trilha da DevMedia com foco em Programação Orientada a Objetos e separação de responsabilidades.

## Demonstração

![Demonstração do Jogo da Memória](assets/demo_jogo_memoria.gif)

## Funcionalidades

- Tabuleiro **4x4** com 16 cartas (8 pares de emojis) embaralhadas a cada partida (`Collections.shuffle`).
- Placar em tempo real no cabeçalho com **Pares encontrados (`0/8`)**, **Erros consecutivos** (conforme o nível escolhido), **Jogadas** e **Erros totais**.
- Seleção de **nível de dificuldade** no início de cada partida (`Fácil`, `Médio` ou `Difícil`), **placar da sessão** (recorde de menos jogadas), **cronômetro** e opção de **jogar novamente** sem encerrar o programa.
- Validação completa de entrada: bloqueia letras/textos, números fora do intervalo `1–16`, repetição da mesma carta na jogada, cartas de pares já descobertos, opções inválidas de dificuldade e respostas inválidas ao jogar novamente.
- Limpeza de tela via códigos ANSI e pausa de `1,5s` (`Thread.sleep`) ao errar para memorização das cartas.
- Condições de **vitória** (todos os 8 pares encontrados) e **derrota** (atingir o limite de erros consecutivos do nível escolhido; o contador de erros consecutivos zera ao acertar um par).

## Checkpoint DevMedia — Evolução do Projeto

**Opção escolhida:** Opção 1 (Especificação guiada).

### Recursos implementados e como usar

1. **Recurso 1 — Jogadas e erros totais**
   - Contabiliza todas as tentativas (`Jogadas`) e o total acumulado de erros da partida (`Erros totais`), ambos zerados ao iniciar cada nova partida.
   - **Como usar:** acompanhe os contadores `Jogadas: X` e `Erros totais: Y` no cabeçalho do tabuleiro a cada jogada; ao vencer, o total de jogadas realizadas também é exibido na mensagem de vitória.

2. **Recurso 2 — Níveis de dificuldade**
   - Permite escolher o limite de erros consecutivos antes de começar cada partida:
     - `[1] Fácil` — até **8** erros consecutivos
     - `[2] Médio` — até **5** erros consecutivos
     - `[3] Difícil` — até **3** erros consecutivos
   - **Como usar:** ao iniciar a partida, digite `1`, `2` ou `3`. Entradas não numéricas ou fora do intervalo são rejeitadas até que uma opção válida seja informada. O limite escolhido aparece no cabeçalho (`Erros consecutivos: X/<limite>`) e na mensagem de derrota.

3. **Recurso 3 — Placar da sessão (melhor resultado)**
   - Registra o menor número de jogadas obtido em uma vitória durante a sessão atual (`melhorResultado`), preservando o recorde entre partidas consecutivas.
   - **Como usar:** vença uma ou mais partidas na mesma execução; a mensagem de vitória exibe o seu menor número de jogadas registrado na sessão.

4. **Recurso 4 — Cronômetro da partida**
   - Mede o tempo decorrido desde o início da partida (logo após a escolha da dificuldade) até o encerramento (vitória ou derrota).
   - **Como usar:** jogue normalmente; ao final da partida, o terminal exibe `Tempo de jogo: <segundos> segundos`.

5. **Loop de nova partida (Jogar novamente)**
   - Ao final de cada partida (vitória ou derrota), pergunta se o jogador deseja iniciar uma nova partida sem encerrar o programa, permitindo acumular e superar o placar da sessão.
   - **Como usar:** responda `S` (ou `Sim`) para jogar novamente escolhendo uma nova dificuldade, ou `N` (ou `Não`) para encerrar. Entradas inválidas são validadas e solicitadas novamente.

### Classes alteradas e papel de cada alteração

| Classe alterada | Papel da alteração |
|---|---|
| `src/JogoMemoria.java` | Substituiu a constante fixa `LIMITE_DE_ERROS` pelo atributo `limiteDeErros`; adicionou `jogadas`, `errosTotais`, `melhorResultado` e `inicioDaPartida`; criou `escolherNivel()`, o loop de nova partida em `iniciar()` com `desejaJogarNovamente()`, atualização do recorde da sessão, cálculo do tempo de jogo e exibição das novas mensagens finais. |
| `src/Tabuleiro.java` | Atualizou o método `exibir(...)` para receber `limiteDeErros`, `jogadas` e `errosTotais`, exibindo o limite dinâmico de erros consecutivos e os novos contadores (`Jogadas` e `Erros totais`) no cabeçalho. |
| `src/Entrada.java` | Adicionou `lerConfirmacao(String mensagem)` para validar respostas de sim/não (`S`/`Sim` e `N`/`Não`) no loop de nova partida e aplicou `trim()` em `lerNumero` para tolerar espaços acidentais mantendo a validação numérica. |

> As classes `Main.java`, `Baralho.java` e `Carta.java` foram preservadas intactas, mantendo a arquitetura original de 6 classes.

### Autor

- **Nome completo:** Flávio Leandro do Nascimento Félix
- **GitHub:** [https://github.com/fau-33](https://github.com/fau-33)

## Arquitetura do Projeto

| Classe | Responsabilidade |
|---|---|
| `Main.java` | Ponto de entrada da aplicação; instancia e inicia o jogo. |
| `JogoMemoria.java` | Orquestra o fluxo da partida, escolha de dificuldade, contadores, recorde da sessão, cronômetro, validações, regras de acerto/erro, pausa, loop de nova partida e atualização da tela. |
| `Baralho.java` | Cria os 8 pares de cartas, embaralha, vira e esconde cartas não encontradas. |
| `Carta.java` | Representa cada carta com identificador, emoji e estados (`virada` e `encontrada`). |
| `Tabuleiro.java` | Renderiza o cabeçalho com placar dinâmico e a grade 4x4 no terminal. |
| `Entrada.java` | Gerencia a leitura segura de números, textos e confirmações (S/N) pelo teclado via `Scanner`. |

## Tecnologias

- Java 21 (JDK)
- IntelliJ IDEA

## Jogar online no GitHub Codespaces

Você pode abrir e jogar diretamente no navegador usando o GitHub Codespaces (gratuito em contas pessoais do GitHub):

[![Open in GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://codespaces.new/fau-33/JogoDaMemoria)

Assim que o terminal carregar, execute:

```bash
javac -encoding UTF-8 -d out src/*.java && java -cp out Main
```

## Como executar

Clone o repositório e execute pelo terminal (recomendado para suporte a limpeza de tela ANSI e emojis coloridos):

```bash
git clone https://github.com/fau-33/JogoDaMemoria.git
cd JogoDaMemoria
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```
