import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);

        double codprodum, numpecasum, valorunium, codprodsec, numpecasec, valorunisec, total;

        System.out.println("Qual é o código da peça 1?");
        codprodum = Double.valueOf(scan.nextLine());
        System.out.println("Quantas peças 1 você comprou?");
        numpecasum = Double.valueOf(scan.nextLine());
        System.out.println("Qual é o valor unitário da peça 1?");
        valorunium = Double.valueOf(scan.nextLine());
        System.out.println("Qual é o código da peça 2?");
        codprodsec = Double.valueOf(scan.nextLine());
        System.out.println("Quantas peças 2 você comprou?");
        numpecasec = Double.valueOf(scan.nextLine());
        System.out.println("Qual é o valor unitário da peça 2?");
        valorunisec = Double.valueOf(scan.nextLine());

        total = (valorunium * numpecasum) + (valorunisec * numpecasec);

        System.out.println("Total a pagar: R$" + total);
    }
}
