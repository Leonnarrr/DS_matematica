import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);

        double a, b,c, areatriretan, areacir, areatrape, areaquad, arearetan;
        System.out.println("Insira o valor de A: ");
        a = Double.valueOf(scan.nextLine());
        System.out.println("Insira o valor de B: ");
        b = Double.valueOf(scan.nextLine());
        System.out.println("Insira o valor de C: ");
        c = Double.valueOf(scan.nextLine());

        areatriretan = (a * c) / 2;
        areacir = Math.PI * Math.pow(c, 2);
        areatrape = (a + b) * c / 2;
        areaquad = Math.pow(b, 2);
        arearetan = a * b;

        System.out.println("Triângulo: " + areatriretan);
        System.out.println("Círculo: " + areacir);
        System.out.println("Trapézio: " + areatrape);
        System.out.println("Quadrado: " + areaquad);
        System.out.println("Retângulo: " + arearetan);
    }
}
