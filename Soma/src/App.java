import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        double first;
        double second;
        System.out.println("Input the first value: ");
        first = Double.valueOf(input.nextLine());
        System.out.println("Input the second value: ");
        second = Double.valueOf(input.nextLine());
        double sum = first + second;
        System.out.println("A soma deu " + sum);
    }
}