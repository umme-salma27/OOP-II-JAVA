package basicJava;

public class Car extends Vehicle{
	private int speed=50;
	public Car() {
		super(100);
		System.out.println("Car is created");
		
	}
	public void display() {
		super.display();
		System.out.println("Car speed is ="+speed);
		
	}

	public static void main(String[] args) {
		Car c=new Car();
		c.display();

	}

}
