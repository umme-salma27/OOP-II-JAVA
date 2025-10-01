package basicJava;
import java.util.Scanner;
public class RectangleAreaCalculator {
	int height,width;
	Scanner input=new Scanner(System.in);
	
	void calculateArea() {
		System.out.print("Enter height = ");
		 height=input.nextInt();
		 System.out.print("Enter weight = ");
		 width=input.nextInt();
		 int result=height*width;
		 System.out.println("Area  = "+result);
	}
	
	
	public static void main(String[] args) {
		RectangleAreaCalculator Rectangle=new RectangleAreaCalculator();
		Rectangle.calculateArea();
	}
}
