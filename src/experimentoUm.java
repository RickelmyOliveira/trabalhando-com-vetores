import java.util.Scanner;

public class experimentoUm {
    public static void main (String[] args){

        System.out.println("Digite o tamanho do vetor: ");
        Scanner sc = new Scanner(System.in);

        int tamanhoDoVetor = sc.nextInt();
        int vetorDoUsuario[] = new int[tamanhoDoVetor];


        for (int i = 0; i < tamanhoDoVetor; i++){
            System.out.println("Digite o valor da posição "+i+" do seu vetor: ");
            vetorDoUsuario[i] = sc.nextInt();
        }

        System.out.println("Vetor na ordem digitada pelo usuario");
        exibirVetor(vetorDoUsuario);

        System.out.print("Vetor em ordem crescente: ");
        exebirVetorDeModoCrescente(vetorDoUsuario);


        sc.nextLine();
        System.out.println("Digite uma frase ou palava: ");
        String entradaUsuario = sc.nextLine();

        int quantidadeCaracteres = entradaUsuario.length();

        System.out.println("A quantidade de caracteres é: "+quantidadeCaracteres);


        sc.close();

    }

    private static void exebirVetorDeModoCrescente(int[] vetorDoUsuario){

        for (int i = 0; i < vetorDoUsuario.length; i++){
            for (int j = i; j < vetorDoUsuario.length; j++){
                if (vetorDoUsuario[j] < vetorDoUsuario[i]){
                    int aux = vetorDoUsuario[i];
                    vetorDoUsuario[i] = vetorDoUsuario[j];
                    vetorDoUsuario[j] = aux;
                }
            }
            System.out.println(vetorDoUsuario[i]);
        }
    }

    private static void exibirVetor(int[] vetorDoUsuario){
        for (int i = 0; i < vetorDoUsuario.length; i++){
            System.out.println(vetorDoUsuario[i]);
        }
    }
}
