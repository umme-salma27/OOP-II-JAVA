package basicJava;
import java.util.Scanner;
public class CircleAreaCalculator {
	int radius;
	public CircleAreaCalculator(int radius) {
		this. radius=radius;
	}
	public double calculateArea(){
		return 3.1416*(radius*radius);
	}

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int r;
		System.out.print("Enter the value of radius = ");
		r=input.nextInt();
		CircleAreaCalculator Circle=new  CircleAreaCalculator(r);
		double area = Circle.calculateArea();

        System.out.printf("Area of a Circle = %.2f%n", area); 
	}

}
