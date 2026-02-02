import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a hora inicial e a hora final de um jogo:");
        int horaIncial = sc.nextInt();
        int horaFinal = sc.nextInt();
        
        if (horaFinal > horaIncial) {
            System.out.println("O jogo durou " + (horaFinal - horaIncial) + " horas.");
        } else {
            System.out.println("O jogo durou " + (24 - horaIncial + horaFinal) + " horas.");
        }
    }
}
