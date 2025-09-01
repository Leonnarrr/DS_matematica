import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scan = new Scanner(System.in);

        double perhour, hours, salary, number;

        System.out.println("Qual o ID do funcionário?");
        number = Double.valueOf(scan.nextLine());
        System.out.println("Quanto o caba ganha por hora?");
        perhour = Double.valueOf(scan.nextLine());
        System.out.println("Quantas horas o caba trabalhou?");
        hours = Double.valueOf(scan.nextLine());

        salary = perhour * hours;
        System.out.println( "O número do funcionário é " + number +
            ", O salário do caba é: R$" + salary);
    }
}
