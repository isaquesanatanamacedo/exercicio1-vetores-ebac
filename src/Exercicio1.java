import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {
        System.out.println("Bem-Vindo, escolha o tamanho do vetor de numeros inteiros:");
        Scanner scanner = new Scanner(System.in);

        int tamanhoVetor = scanner.nextInt();
        int[] vetorUser = new int[tamanhoVetor];


        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println("Digite o numero inteiro da posição " + i + " do seu vetor:");
            vetorUser[i] = scanner.nextInt();

        }

        for (int i = 0; i < vetorUser.length; i++) {
            if (vetorUser[i] % 2 == 0) {
                vetorUser[i] = vetorUser[i] * 2;
            }else {
                vetorUser[i] = (int) Math.pow(vetorUser[i],2);
            }



        }
        System.out.println("Se o numero for par é multiplicado por 2, se for impar ele é elevado a 2. \nResultado:");
        exibeVetor(vetorUser);
    }







    private static void exibeVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }
    }
}
