# Jogo da Memória em Java (Terminal)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/Arquitetura-POO-0A66C2?style=for-the-badge)
![Terminal](https://img.shields.io/badge/Interface-Terminal%20ANSI-181717?style=for-the-badge&logo=gnubash&logoColor=white)

![Jogo da Memória em Java](assets/jogo_memoria_java_devmedia.jpeg)

Jogo da memória 4x4 desenvolvido em Java para execução no terminal, construído passo a passo seguindo a trilha da DevMedia com foco em Programação Orientada a Objetos e separação de responsabilidades.

## Demonstração

🎥 [Assistir vídeo de demonstração do jogo](assets/video_jogo_memoria.mp4)

## Funcionalidades

- Tabuleiro **4x4** com 16 cartas (8 pares de emojis) embaralhadas a cada partida (`Collections.shuffle`).
- Placar em tempo real no cabeçalho com **Pares encontrados (`0/8`)** e **Erros consecutivos (`0/5`)**.
- Validação completa de entrada: bloqueia letras/textos, números fora do intervalo `1–16`, repetição da mesma carta na jogada e cartas de pares já descobertos.
- Limpeza de tela via códigos ANSI e pausa de `1,5s` (`Thread.sleep`) ao errar para memorização das cartas.
- Condições de **vitória** (todos os 8 pares encontrados) e **derrota** (5 erros consecutivos; o contador zera ao acertar um par).

## Arquitetura do Projeto

| Classe | Responsabilidade |
|---|---|
| `Main.java` | Ponto de entrada da aplicação; instancia e inicia o jogo. |
| `JogoMemoria.java` | Orquestra o fluxo da partida, validações, regras de acerto/erro, pausa e atualização da tela. |
| `Baralho.java` | Cria os 8 pares de cartas, embaralha, vira e esconde cartas não encontradas. |
| `Carta.java` | Representa cada carta com identificador, emoji e estados (`virada` e `encontrada`). |
| `Tabuleiro.java` | Renderiza o cabeçalho com placar e a grade 4x4 no terminal. |
| `Entrada.java` | Gerencia a leitura segura de números e textos pelo teclado via `Scanner`. |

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
