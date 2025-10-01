package basicJava;
import java.util.Scanner;
import java.util.ArrayList;
public class Person {
    private String name;
    private int age;
    
    public Person(String name,int age) {
    	this.name=name;
    	this.age=age;
    }
    public void display()
    {
    	System.out.println("Name : "+name);
    	System.out.println("Age : "+age);
    }
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		ArrayList<Person> people=new ArrayList<>();
		
		System.out.print("Enter the number of people : ");
		int n=input.nextInt();
		input.nextLine();
		for(int i=0;i<n;i++)
		{
			System.out.print("Enter name of person " + (i+1) + ":");
			String name=input.nextLine();
			
			System.out.print("Enter age of person " + (i+1) + ":");
			int age=input.nextInt();
			input.nextLine();
			people.add(new Person(name, age));
		}
		for(Person p:people) {
			p.display();
		}
	}
}
