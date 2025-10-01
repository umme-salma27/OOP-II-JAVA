package basicJava;

public class Girl extends Human{
	@Override
	void eat() {
		System.out.println("Girl is Eating...");
	}

	public static void main(String[] args) {
		Girl g=new Girl();
		g.eat();

	}

}
