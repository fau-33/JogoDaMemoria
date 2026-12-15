import java.util.Scanner;

public class Entrada {
    private Scanner scanner;

    public void iniciar() {
        scanner = new Scanner(System.in);
    }

    public int lerNumero(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine();

            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas um número.");
            }
        }
    }

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    public boolean lerConfirmacao(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem).trim().toLowerCase();

            if (resposta.equals("s") || resposta.equals("sim")) {
                return true;
            }
            if (resposta.equals("n") || resposta.equals("nao") || resposta.equals("não")) {
                return false;
            }

            System.out.println("Resposta inválida. Digite S para sim ou N para não.");
        }
    }

    public void fechar() {
        scanner.close();
    }
}