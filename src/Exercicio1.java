import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-Vindo, Digite um nome e digitarei ao contrario");
        String Nome = scanner.nextLine();

        char[] letras = Nome.toCharArray();

        for (int i = 0; i < letras.length / 2; i++) {
            char aux = letras[i];
            letras[i] = letras[letras.length - 1 - i];
            letras[letras.length - 1 - i] = aux;
        }



        exibevetor(letras);


    }

    private static void exibevetor(char[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
        }
    }
}
