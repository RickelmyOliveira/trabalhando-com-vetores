import java.util.Scanner;

public class experimentoDois {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o tamanho do vetor a ser usado: ");
        int tamanhoDoVetor = sc.nextInt();
        int vetorDoUsuario[] = new int [tamanhoDoVetor];
        int vetorDoUsuarioResultado[] = new int [tamanhoDoVetor];

        for (int i = 0; i < tamanhoDoVetor; i++){
            System.out.println("Digite o elemento que ocupara a posição "+i+" no vetor");
            vetorDoUsuario[i] = sc.nextInt();
        }

        for (int i = 0; i < vetorDoUsuario.length; i++){
            if (vetorDoUsuario[i] % 2 == 0){
                vetorDoUsuarioResultado[i] = vetorDoUsuario[i] * 2;
            } else {
                vetorDoUsuarioResultado[i] = (int) Math.pow(vetorDoUsuario[i],2);
            }
        }

        System.out.println("Vetor do usuario");
        for (int i = 0; i < vetorDoUsuario.length; i++){
            System.out.println(vetorDoUsuario[i]);
        }

        System.out.println("Novo vetor: ");
        for (int i = 0; i < vetorDoUsuarioResultado.length; i++){
            System.out.println(vetorDoUsuarioResultado[i]);
        }

    }

}
