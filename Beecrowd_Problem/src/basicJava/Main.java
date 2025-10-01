package basicJava;
import java.util.Scanner;

public class Main {
    public static void Main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        double d = scanner.nextDouble();

        double wt = (a * 2 + b * 3 + c * 4 + d * 1) / 10;
        System.out.printf("Media: %.1f%n", wt);

        if (wt >= 7.0) {
            System.out.println("Aluno aprovado.");
        } else if (wt < 5.0) {
            System.out.println("Aluno reprovado.");
        } else if (wt >= 5.0 && wt <= 6.9) {
            System.out.println("Aluno em exame.");
            double p = scanner.nextDouble();
            System.out.printf("Nota do exame: %.1f%n", p);
            
            double wt2 = (wt + p) / 2;
            if (wt2 >= 5.0) {
                System.out.println("Aluno aprovado.");
            } else {
                System.out.println("Aluno reprovado.");
            }
            System.out.printf("Media final: %.1f%n", wt2);
        }

       
    }
}
