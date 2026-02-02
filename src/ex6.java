import java.util.Locale;
import java.util.Scanner;   

public class ex6 {
    
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Insira os 3 valores: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        System.out.println("Triangulo: " + String.format("%.3f", (a * c) /2));

        System.out.println("Circulo: " + String.format("%.3f", 3.14159 * Math.pow(c, 2)));

        System.out.println("Trapezio: " + String.format("%.3f", ((a + b) * c) / 2));

        System.out.println("Quadrado: " + String.format("%.3f", Math.pow(b, 2)));

        System.out.println("Retangulo: " + String.format("%.3f", a * b));
        
        sc.close();


    }
}
