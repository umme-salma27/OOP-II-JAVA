package basicJava;
import java.util.Scanner;
public class CircleAreaCalculator {
	Scanner input=new Scanner(System.in);
	int r;
	void calculateArea() {
		System.out.print("Enter radius :");
		r=input.nextInt();
		double res=3.1416*r*r;
		System.out.print("Area is :"+res);
	}
	
	public static void main(String[] args) {
		CircleAreaCalculator obj=new CircleAreaCalculator();
		obj.calculateArea();

	}

}
