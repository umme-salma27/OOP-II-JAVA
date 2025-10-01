package calculation;
import java.util.Scanner;
public class Circle {
   double r;
    void setData() {
       Scanner input = new Scanner(System.in);
       System.out.print("Enter the radius of the circle: ");
       r = input.nextInt();
   }
   void Display()
   {
	   double area=3.1416*r*r;
	   System.out.println("Area of a Circle :"+area);  
   }
   
}
