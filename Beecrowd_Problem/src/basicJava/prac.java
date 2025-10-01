package basicJava;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        // Sort a, b, c in descending order
        if (a < b) {
            double temp = a;
            a = b;
            b = temp;
        }
        if (a < c) {
            double temp = a;
            a = c;
            c = temp;
        }
        if (b < c) {
            double temp = b;
            b = c;
            c = temp;
        }

        // Check triangle type
        if (a >= b + c) {
            System.out.println("NAO FORMA TRIANGULO");
        } else {
            if (a * a == b * b + c * c) {
                System.out.println("TRIANGULO RETANGULO");
            } else if (a * a > b * b + c * c) {
                System.out.println("TRIANGULO OBTUSANGULO");
            } else if (a * a < b * b + c * c) {
                System.out.println("TRIANGULO ACUTANGULO");
            }

            if (a == b && b == c) {
                System.out.println("TRIANGULO EQUILATERO");
            } else if ((a == b || b == c || a == c) && (a != b || b != c || c != a)) {
                System.out.println("TRIANGULO ISOSCELES");
            }
        }
    }
}