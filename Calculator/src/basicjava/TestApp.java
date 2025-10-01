package basicjava;

public class TestApp {

	public static void main(String[] args) {
		Calculator cal=new Calculator();
		System.out.println("Sum of default constructor = "+cal.add());
		System.out.println("Multiplication of default constructor = "+cal.multiply());
		
		Calculator cal2=new Calculator(10,20);
		System.out.println("Sum of two numbers = "+cal2.add());
		System.out.println("Multiplication of two numbers = "+cal2.multiply());
		
		System.out.println("Sum of two numbers from overloading method = "+cal2.add(30,10));
		System.out.println("Multiplication of two numbers from overloading method = "+cal2.multiply(30,10));
	}

}
