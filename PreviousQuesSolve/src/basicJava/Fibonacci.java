package basicJava;
import java.util.Scanner;
public class Fibonacci {

	public static void main(String[] args) {
	Scanner input=new Scanner(System.in);
	System.out.println("Enter the number of item : ");
	int n=input.nextInt();
	int f=0,s=1;
	System.out.print("Fibonacci series :"+ f + " , " +s);
	for(int i=1;i<=n;i++)
	{
		
		int next=f+s;
		System.out.print(" , "+next);
		f=s;
		s=next;
		
	}
	

	}

}
