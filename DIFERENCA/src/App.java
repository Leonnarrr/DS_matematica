import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int first, second, third, fourth, difer;
        System.out.println("Insira o primeiro valor: ");
        first = Integer.valueOf(input.nextLine());
        System.out.println("Insira o segundo valor: ");
        second = Integer.valueOf(input.nextLine());
        System.out.println("Insira o terceiro valor: ");
        third = Integer.valueOf(input.nextLine());
        System.out.println("Insira o quarto valor: ");
        fourth = Integer.valueOf(input.nextLine());

        difer = (first * second - third * fourth);

        System.out.println("A diferença é: " + difer);
    }
}
