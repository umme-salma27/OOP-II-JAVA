package basicJava;

public class Boy extends Human{
	@Override
	void eat() 
	{
		System.out.println("Boy is Eating...");
	}

	public static void main(String[] args) {
		Boy b=new Boy();
		b.eat();
	}

}
