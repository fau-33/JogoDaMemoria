public class Main {
    public static void main(String[] args) {
        Carta carta = new Carta(1, "🐱");

        System.out.println("Identificador: " + carta.retornaIdentificador());
        System.out.println("Figura: " + carta.retornaEmoji());
    }
}