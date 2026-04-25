import java.util.Scanner;

public class experimentoTres {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma palavra: ");
        String entradaUsuario = sc.nextLine();

        char[] palavra = entradaUsuario.toCharArray();

        System.out.println("Palavra invertida: ");
        for(int i =  palavra.length - 1;i >= 0; i-- ){
            System.out.print(palavra[i]);
        }

    }
}
