package basicJava;

public class Boat extends Vehicle{
	
	private String material;
	public Boat(String material,int speed) {
		super(speed);
		this.material=material;
	}
	public void slowSpeed()
	{
		System.out.println("Boat floating");
	}
	public void move()
	{
		System.out.println("Car made of "+material+ " and sailed with speed = "+speed);
	}
}
