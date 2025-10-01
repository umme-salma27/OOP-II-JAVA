package basicJava;
import java.util.Scanner;
public class Equation_Solve {
	int A,B,C,D;
	void display()
	{
       Scanner input=new Scanner(System.in);
		
		System.out.print("Enter the value of A = ");
		A=input.nextInt();
		
		System.out.print("Enter the value of B = ");
		B=input.nextInt();
		
		System.out.print("Enter the value of C = ");
		C=input.nextInt();
		
		System.out.print("Enter the value of D = ");
		D=input.nextInt();
		
		int resultA=(A * B - C * D);
		int resultB=(2 * A - B + 3 * D);
		int resultC = (A * A + B * B - C * C + D * D);
		int resultD = (A * A * A + B - C * C);
		
		 System.out.println("Result of (A * B - C * D): " + resultA);
	     System.out.println("Result of (2A - B + 3D): " + resultB);
	     System.out.println("Result of (A^2 + B^2 - C^2 + D^2): " + resultC);
         System.out.println("Result of (A^3 + B - C^2): " + resultD);
	}
	public static void main(String[] args) {
		Equation_Solve obj1 = new Equation_Solve();
		obj1.display();
	}

}
