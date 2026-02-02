import java.util.Locale;
import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
         
        //peça 1
        System.out.println("Digite o código da peça 1: ");
        int codpeca1 = sc.nextInt();

        System.out.println("Digite a quantidade da peça 1: ");
        int quantpeca1 = sc.nextInt();

        System.out.println("Digite o valor unitário da peça 1: ");
        double valorpeca1 = sc.nextDouble();

        //peça 2
        System.out.println("Digite o código da peça 2: ");
        int codpeca2 = sc.nextInt();

        System.out.println("Digite a quantidade da peça 2 ");
        int quantpeca2 = sc.nextInt();

        System.out.println("Digite o valor unitário da peça 2: ");
        double valorpeca2 = sc.nextDouble();


        System.out.println("VALOR A PAGAR: R$ %.2f".formatted((quantpeca1 * valorpeca1) + (quantpeca2 * valorpeca2)));

    
        
    }
}
