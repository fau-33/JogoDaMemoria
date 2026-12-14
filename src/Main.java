public class Main {
    public static void main(String[] args) {
        Baralho baralho = new Baralho();
        baralho.iniciarBaralho();

        System.out.println("Cartas: " + baralho.retornaQuantidadeDeCartas());
        System.out.println("Pares: " + baralho.retornaQuantidadeDePares());

        for (int numero = 1; numero <= baralho.retornaQuantidadeDeCartas(); numero++) {
            Carta carta = baralho.retornaCarta(numero);
            System.out.printf("Posição %02d | Identificador: %02d: %s%n", numero,
                    carta.retornaIdentificador(), carta.retornaEmoji());
        }
    }
}