package calculation;
import java.util.Scanner;
public class Triangle {
	double base, height;

    public void setData() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the base of the triangle: ");
        base = scanner.nextDouble();
        System.out.print("Enter the height of the triangle: ");
        height = scanner.nextDouble();
    }
	  
	   void Display()
	   {
		   double area=(base*height)/2;
	   
		   System.out.println("Area of a Triangle :"+area);  
	   }
}
