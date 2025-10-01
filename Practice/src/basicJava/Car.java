package basicJava;

public class Car extends Vehicle{

	private String material;
	public Car(String material,int speed) {
		super(speed);
		this.material=material;
	}
	public void breakk()
	{
		System.out.println("Car break");
	}
	public void move() {
		System.out.println("Car made of "+material+" and its speed = "+speed);
	}
}
