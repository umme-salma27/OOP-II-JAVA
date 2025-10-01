package basicJava;

public class Information
{
	String name="Umme Salma";
	String id="0622320205101027";
	String address="Enayetpur";
	String dept="CSE";
	String favGame="Football";
	
	void display()
	{
		System.out.println("Name = "+name);
		System.out.println("ID = "+id);
		System.out.println("Address = "+address);
		System.out.println("Department = "+dept);
		System.out.println("Favourite Game = "+favGame);
	}
	public static void main(String[] args) {
		Information obj1 = new Information();
		obj1.display();
	}
}
