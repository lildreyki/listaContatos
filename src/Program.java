import java.util.Locale;
import java.util.Scanner;

public class Program {
    void main() {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.println();

        IO.print("Digite um número: ");
        int num = sc.nextInt();

        for (int i = num; i >= 0; i--) {
            IO.println("Contagem regressiva, " + i + " s.");
        }

        double aux = num%2;
        if (aux == 0) {
            IO.println("Par");
        } else {
            IO.println("Ímpar");
        }

    }
}
