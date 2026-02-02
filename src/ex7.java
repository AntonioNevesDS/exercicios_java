import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite um nímero: ");
        int numero = sc.nextInt();

        if (numero < 0){
          System.out.println("Número negativo");
        }else if (numero > 0) {
           System.out.println("Número positivo");
        }else {
          System.out.println("Número é zero");
        }
        sc.close();
 }
}