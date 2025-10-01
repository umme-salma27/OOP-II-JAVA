package basicJava;

public class Calculator 
{
	    int num1, num2;

	    // Constructor with no parameters
	    Calculator() {
	        num1 = 0;
	        num2 = 0;
	    }

	    // Function to add two numbers
	    public int add() {
	        return num1 + num2;
	    }

	    // Function to multiply two numbers
	    public int multiply() {
	        return num1 * num2;
	    }

	    // Overloaded sum method to add three numbers
	    public int sum(int num3) {
	        return num1 + num2 + num3;
	    }

	    // Overloaded multiply method to multiply three numbers
	    public int multiply(int num3) {
	        return num1 * num2 * num3;
	    }
	}

	class TestApp {
	    public static void main(String[] args) {
	        // Create an object of Calculator class
	        Calculator calc = new Calculator();

	        // Set values for num1 and num2
	        calc.num1 = 10;
	        calc.num2 = 5;

	        // Call add() and multiply() functions
	        int resultAdd = calc.add();
	        int resultMultiply = calc.multiply();

	        // Call overloaded sum() and multiply() methods
	        int resultAdd3 = calc.sum(3);
	        int resultMultiply3 = calc.multiply(2);

	        // Print the results
	        System.out.println("Addition: " + resultAdd);
	        System.out.println("Multiplication: " + resultMultiply);
	        System.out.println("Addition of three numbers: " + resultAdd3);
	        System.out.println("Multiplication of three numbers: " + resultMultiply3);
	    }
}

