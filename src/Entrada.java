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
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas um número.");
            }
        }
    }

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    public void fechar() {
        scanner.close();
    }
}