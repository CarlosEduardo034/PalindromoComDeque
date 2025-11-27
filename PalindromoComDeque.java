import java.text.Normalizer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class PalindromoComDeque {

    public static String limparEntrada(String texto) {
        texto = texto.toLowerCase();
        texto = Normalizer.normalize(texto, Normalizer.Form.NFD);
        texto = texto.replaceAll("[^a-z0-9]", ""); 
        return texto;
    }

    public static boolean verificarPalindromo(String entrada) {
        String limpa = limparEntrada(entrada);

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : limpa.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            char inicio = deque.removeFirst();
            char fim = deque.removeLast();
            if (inicio != fim) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma palavra, número, data ou frase:");
        String texto = sc.nextLine();

        if (verificarPalindromo(texto)) {
            System.out.println("É um palíndromo");
        } else {
            System.out.println("Não é um palíndromo");
        }

        sc.close();
    }
}
