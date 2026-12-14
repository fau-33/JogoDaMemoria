import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {
    private List<Carta> cartas;

    public void iniciarBaralho() {
        cartas = new ArrayList<>();

        adicionarPar(1, "🐱");
        adicionarPar(2, "🐶");
        adicionarPar(3, "🍎");
        adicionarPar(4, "🍌");
        adicionarPar(5, "⚽");
        adicionarPar(6, "🏀");
        adicionarPar(7, "🌟");
        adicionarPar(8, "✨");
    }

    public void embaralharCartas() {
        Collections.shuffle(cartas);
    }

    public Carta retornaCarta(int numero) {
        if (numero < 1 || numero > cartas.size()) {
            return null;
        }
        return cartas.get(numero - 1);
    }

    public int retornaQuantidadeDeCartas() {
        return cartas.size();
    }

    public int retornaQuantidadeDePares() {
        return cartas.size() / 2;
    }

    public void virarCarta(int numero) {
        retornaCarta(numero).defineVirada(true);
    }

    public void esconderCartasNaoEncontradas() {
        for (Carta carta : cartas) {
            if (!carta.retornaEncontrada()) {
                carta.defineVirada(false);
            }
        }
    }

    private void adicionarPar(int identificador, String emoji) {
        cartas.add(new Carta(identificador, emoji));
        cartas.add(new Carta(identificador, emoji));
    }
}