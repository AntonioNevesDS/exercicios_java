import java.util.Scanner;

public class wh3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println(" informe o combustível abastecido (1.Álcool 2.Gasolina 3.Diesel 4.Fim):");
        int tipo = sc.nextInt();

        int alcool = 0;
        int gasolina = 0;
        int diesel = 0;

        while (tipo != 4) {
            if (tipo == 1) {
                alcool++;
            } else if (tipo == 2) {
                gasolina++;
            } else if (tipo == 3) {
                diesel++;
            }

            System.out.println(" informe o combustível abastecido (1.Álcool 2.Gasolina 3.Diesel 4.Fim):");
            tipo = sc.nextInt();
        }

        System.out.println("MUITO OBRIGADO");
        System.out.println("Alcool: " + alcool);
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Diesel: " + diesel);
    }
}
