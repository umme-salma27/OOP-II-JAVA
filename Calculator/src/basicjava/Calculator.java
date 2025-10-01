package basicjava;

public class Calculator {
	int a,b;

	public Calculator()
	{
		this.a=0;
		this.b=0;
	}
	public Calculator(int a,int b)
	{
		this.a=a;
		this.b=b;
	}
	public int add()
	{
		return a+b;
	}
	public int add(int a,int b)
	{
		return a+b;
	}
	
	public int multiply()
	{
		return a*b;
	}
	public int multiply(int a,int b)
	{
		return a*b;
	}

}
