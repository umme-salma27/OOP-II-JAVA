package basicJava;

public class Calculate_Sum2 {
    double sum; // Change sum to double to handle decimal values

    // Constructor overloading to calculate sum
    public Calculate_Sum2(int a, int b) {
        sum = a + b;
    }

    public Calculate_Sum2(int a, int b, int c) {
        sum = a + b + c;
    }

    public Calculate_Sum2(double a, double b) {
        sum = a + b; // No need to cast, sum is now double
    }

    public void displaySum() {
        System.out.println("Sum: " + sum);
    }

    public static void main(String[] args) {
        Calculate_Sum2 sum1 = new Calculate_Sum2(5, 10);
        sum1.displaySum();

        Calculate_Sum2 sum2 = new Calculate_Sum2(5, 10, 15);
        sum2.displaySum();

        Calculate_Sum2 sum3 = new Calculate_Sum2(5.5, 10.2);
        sum3.displaySum();
    }
}