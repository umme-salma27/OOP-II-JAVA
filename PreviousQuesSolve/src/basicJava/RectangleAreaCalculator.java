package basicJava;
import java.util.Scanner;
public class RectangleAreaCalculator {
	int height,weight;
	public RectangleAreaCalculator(int height,int weight) {
		this. height= height;
		this.weight=weight;
	}
	
     public int calculateArea() {
		return height*weight;
	}
	
	public static void main(String[] args) {
	
		Scanner input=new Scanner(System.in);
		System.out.print("Enter the value of Height = ");
		int h=input.nextInt();
		System.out.print("Enter the value of Weight = ");
		int w=input.nextInt();
		
		RectangleAreaCalculator Rectangle =new RectangleAreaCalculator(h,w);
		System.out.print("Area of Rectangle = "+Rectangle.calculateArea());
		

	}

}
