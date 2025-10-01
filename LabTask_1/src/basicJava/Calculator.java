package basicJava;
import java.util.Scanner;

public class Calculator
{
	Scanner input = new Scanner(System.in);
	int a,b;
	
	void display()
	{
		System.out.print("Enter a value of a = ");
	    int a=input.nextInt();
		System.out.print("Enter a value of b = ");
		int b=input.nextInt();
		double div=(double) a/b;
		System.out.println("Summation = "+(a+b));
		System.out.println("Subtraction = "+(a-b));
		System.out.println("Multiplication = "+(a*b));
		System.out.println("Division = "+div);
	}
	public static void main(String[] args) {
		Calculator obj = new Calculator();
		obj.display();
	}
}
