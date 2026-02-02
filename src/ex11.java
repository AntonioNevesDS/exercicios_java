import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Cachorro quente | 2 - X-Salada | 3 - X-Bacon | 4 - Torrada | 5 - Refrigerante");
        System.out.println("Digite o código do item e a quantidade:");
        
        int codigo = sc.nextInt();
        int quantidade = sc.nextInt();
        double total;

        switch (codigo) {
            case 1:
                total = quantidade * 4.00;
                break;
            case 2:
                total = quantidade * 4.50;
                break;
            case 3:
                total = quantidade * 5.00;
                break;
            case 4:
                total = quantidade * 2.00;
                break;
            case 5:
                total = quantidade * 1.50;
                break;
            default:
                System.out.println("Código inválido.");
                sc.close();
                return; 
        }

        System.out.printf("Total: R$ %.2f%n", total);
        sc.close();
    }
}