import java.util.IllegalFormatCodePointException;
import java.util.Random;
import java.util.Scanner;

public class JogoDeAdivinhação {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numeroGerado = new Random().nextInt(100) + 1; //Gera um número aleatório de 1-100
        int tentativas = 0;
        int numeroDigitado = 0;

        while (numeroDigitado != numeroGerado && tentativas <7) {
            System.out.println("Digite um número entre 1 e 100");
            numeroDigitado = leitor.nextInt();
            tentativas++;
            if (numeroDigitado == numeroGerado) {
                System.out.println("Parabéns, você acertou o número em " + tentativas + " tentativas!");
                break; //Interrompe o loop while
            } else if (numeroDigitado > numeroGerado) {
                System.out.println("O número gerado é menor. Tente um número menor!");
            } else {
                System.out.println("O número gerado é maior. Tente um número maior!");
            }
        }
        if (tentativas == 7 && numeroDigitado != numeroGerado) {
            System.out.println("Você não acertou o número em 5 tentativas o número certo era " + numeroGerado);
        }
        leitor.close();
    }
}
