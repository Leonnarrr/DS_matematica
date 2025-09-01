import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        double raio, area;
        final double PI = 3.14159;
        
        System.out.println("Insira valor do raio: ");
        raio = Double.valueOf(input.nextLine());
        area = PI * Math.pow(raio, 2);
        System.out.printf("O valor da área do círculo: %.4f\n", area);
    }
}
