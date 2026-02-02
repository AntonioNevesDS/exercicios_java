import java.util.Scanner;

public class mediaPonderada {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
         
        //nota 1
        System.out.println("Digite a nota 1: ");
        float nota1 = sc.nextFloat();
        System.out.println("digite o peso da nota 1: ");
        float peso1 = sc.nextFloat();
        
        //nota 2 
        System.out.println("Digite a nota 2: ");
        float nota2 = sc.nextFloat();
        System.out.println("digite o peso da nota 2: ");
        float peso2 = sc.nextFloat();

        //nota 3      
        System.out.println("Digite a nota 3: ");
        float nota3 = sc.nextFloat();
        System.out.println("digite o peso da nota 3: ");
        float peso3 = sc.nextFloat();

        //calculo
        float calculo = ((nota1 * peso1) + (nota2 * peso2) + (nota3 * peso3)) / (peso1 + peso2 + peso3);

        System.out.println("A media é: " + calculo);

        sc.close();
    }
}
