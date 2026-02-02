import java.util.Locale;
import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o código do funcionário: ");
        int codFucionario = sc.nextInt();

        System.out.println("Digite a quantidade de horas trabalhadas: ");
        int horasTrabalhadas = sc.nextInt();

        System.out.println("Digite o valor que recebe por hora: ");
        double valorPorHora = sc.nextDouble();

        double salario = (double)horasTrabalhadas * valorPorHora;

        System.out.println(" Number: %d%n Salary: U$ %.2f%n".formatted(codFucionario, salario));
    }
}
