import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        System.out.println("Ola, seja bem-vindo ao nosso sistema, Escolha o tamanho do vetor:");
        Scanner scanner = new Scanner(System.in);

        int tamanhoVetor = scanner.nextInt();
        int[] vetorUser = new int[tamanhoVetor];


        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println("Digite o valor da posição " + i + " do seu vetor");
            vetorUser[i] = scanner.nextInt();
        }

        //Bubble sort
        for (int i = 0; i < vetorUser.length ; i++) {
            for (int j = 0; j < vetorUser.length ; j++) {
                if (vetorUser[j] > vetorUser[i]) {
                    int aux = vetorUser[i];
                    vetorUser[i] = vetorUser[j];
                    vetorUser[j] = aux;
                }
                
            }
            
        }
        exibeVetor(vetorUser);

        scanner.nextLine();

        System.out.println("Agora digite um nome, e te direi quantas vogais o nome tem:");
        String nomeUser = scanner.nextLine();
        char[] Vogais = nomeUser.toCharArray();

        // Bubble sort vogais
        for (int i = 0; i < Vogais.length - 1; i++) {
            for (int j = 0; j < Vogais.length - 1 - i; j++) {
                if (Vogais[j] > Vogais[j + 1]) {
                    char aux = Vogais[j];
                    Vogais[j] = Vogais[j + 1];
                    Vogais[j + 1] = aux;
                }

            }
        }

        // contador vogais
        int contador = 0;

        for (int i = 0; i < Vogais.length; i++) {
            if (Vogais[i] == 'a' || Vogais[i] == 'e' || Vogais[i] == 'i' || Vogais[i] == 'o' || Vogais[i] == 'u'){
                contador++;
            }

        }
        System.out.println("Quantidade de vogais: " + contador);

    }





    private static void exibeVetor(int[] vetor){
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }
    }
}
