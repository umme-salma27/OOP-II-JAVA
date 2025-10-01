package basicjava;

public class Cal_Sum {
	//Method overloading
	public int add(int a,int b)
	{
		return a+b;
	}
	
	public double add(double a,double b,double c)
	{
		return a+b+c;
	}
	
	public int add(int a,int b,int c)
	{
		return a+b+c;
	}
	

	public static void main(String[] args) {
		Cal_Sum sum =new Cal_Sum();
		int s=sum.add(5,10);
		System.out.println("SUM = "+s);
		
		double d=sum.add(5.3,4.9,3.4);
		System.out.println("SUM = "+d);
		
		s=sum.add(5,4,3);
		System.out.println("SUM = "+s);
		
		
	}

}
