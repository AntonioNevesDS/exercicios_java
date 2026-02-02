import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite dois números inteiros: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        if (a % b == 0 || b % a == 0) {
            System.out.println("São múltiplos");
        } else {
            System.out.println("Não são múltiplos");
        }
    }
}
