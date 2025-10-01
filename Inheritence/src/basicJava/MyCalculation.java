package basicJava;

public class MyCalculation extends Calculation{
	
	public void multiplication(int a,int b) {
 	   z=a*b;
 	   System.out.println("Mul = "+z);
   }
	public void division(int a,int b) {
 	   z=a/b;
 	   System.out.println("Div = "+z);
   }
	public static void main(String[] args) {
		MyCalculation C=new MyCalculation();
		C.addition(15,5);
		C.subtraction(15,5);
		C.multiplication(15,5);
		C.division(15,5);
	}

}
