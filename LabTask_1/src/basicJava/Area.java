package basicJava;
import java.util.Scanner;
import java.util.Scanner;

public class Area {
	double r;
	void display()
	{
        Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the radious of a circle = ");
		r=input.nextDouble();
		
		double area=3.1416*r*r;
		
		System.out.printf("Area of a circle = %.2f\n", area);
	}
	public static void main(String[] args) {
		Area obj= new Area();
        obj.display();
	}

}
