package basicJava;

public class Calculate_Sum {

    // Method overloading to calculate sum
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculate_Sum sum = new Calculate_Sum();
        
        int s = sum.add(5, 10);
        System.out.println("sum= " + s);

        s = sum.add(5, 10, 15);
        System.out.println("sum= " + s);

        double d = sum.add(5.0, 9.0);
        System.out.println("sum= " + d);
    }
}
