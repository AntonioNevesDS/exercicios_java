import java.util.Scanner;

public class enquanto {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um número: ");
        int n = sc.nextInt();

        int soma = 0;

        while(n != 0){
            soma += n;
            System.out.println(n);
            n = sc.nextInt();     
        }

        System.out.println(soma);
    
        sc.close();
    }
}
