package basicJava;

public class MyClass {
	public void display()
	{
		Boy b=new Boy("Alice",20);
		Girl g=new Girl("Salma",23);
		
		b.move();
		b.eat();
		b.play();
		
		g.move();
		g.eat();
		g.cook();
	}

	public static void main(String[] args) {
		MyClass m=new MyClass();
		m.display();

	}

}
