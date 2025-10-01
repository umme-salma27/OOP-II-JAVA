package basicjava;

public class Cal_Sum2 {
	//Constructor overloading
	double sum;
	public Cal_Sum2(int a,int b)
	{
		sum=a+b;
	}
	
	public Cal_Sum2(double a,double b)
	{
		sum=a+b;
	}
	
	public Cal_Sum2(int a,int b,int c)
	{
		sum=a+b+c;
	}
	
	public static void main(String[] args) {
		Cal_Sum2 sum1= new Cal_Sum2(2,3);
		System.out.println("SUM = "+sum1.sum);
		
		Cal_Sum2 sum2= new Cal_Sum2(2.5,3);
		System.out.println("SUM = "+sum2.sum);
		
		Cal_Sum2 sum3= new Cal_Sum2(2,3,5);
		System.out.println("SUM = "+sum3.sum);

	}

}
