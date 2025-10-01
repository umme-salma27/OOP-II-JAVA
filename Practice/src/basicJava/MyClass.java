package basicJava;

public class MyClass {
	public void display()
	{
		Car c= new Car("Steel",30);
		Boat b=new Boat("Iron",100);
		
		c.move();
		c.breakk();
		b.slowSpeed();
		b.move();
		
	}

	public static void main(String[] args) {
		MyClass m=new MyClass();
		m.display();

	}

}
