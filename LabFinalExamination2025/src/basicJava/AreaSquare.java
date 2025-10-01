package basicJava;
import java.util.Scanner;
public class AreaSquare {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.print("Enter the side length = ");
		int l=input.nextInt();
		int area=l*l;
		System.out.print("The area of the square = "+area);

	}

}
