package basicJava;
import java.util.Scanner;
class Area {
    int length, breadth;

    Area(int length, int breadth)
    {
        this.length = length;
        this.breadth = breadth;
    }

    int returnArea() 
    {
        return length * breadth;
    }

public static void main(String[] args) 
{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int length = sc.nextInt();

        System.out.print("Enter breadth: ");
        int breadth = sc.nextInt();

        Area rectangle = new Area(length, breadth);
        System.out.println("Area of rectangle: " + rectangle.returnArea());
}
}
