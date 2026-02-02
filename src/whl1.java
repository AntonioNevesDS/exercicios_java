
import java.util.Scanner;

public class whl1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a senha: ");
        int tentativa = sc.nextInt();

        int senha = 2002;

        while (tentativa != senha) {
            System.out.println("Senha invalida.");
            tentativa = sc.nextInt();
        }
          System.out.println("Acesso permitido.");

    }
}
