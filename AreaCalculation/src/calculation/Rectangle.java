package calculation;
import java.util.Scanner;
public class Rectangle {
	double length, width;

    public void setData() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of the rectangle: ");
        length = scanner.nextDouble();
        System.out.print("Enter the width of the rectangle: ");
        width = scanner.nextDouble();
    }
	   void Display()
	   {
		   double area = length * width;
		   System.out.println("Area of a Rectangle :"+area);  
	   }

}
